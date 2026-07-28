package com.dk.service;

import java.time.LocalDate;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dk.dto.ProjectDashboardResponse;
import com.dk.entity.Project;
import com.dk.entity.TaskStatus;
import com.dk.entity.User;
import com.dk.repository.ProjectMemberRepository;
import com.dk.repository.TaskRepository;
import com.dk.security.CurrentUserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProjectDashboardService {

	private final ProjectMemberRepository projectMemberRepository;
	private final TaskRepository taskRepository;
	private final CurrentUserService currentUserService;
	private final ProjectLookupService projectLookupService;

	@Transactional(readOnly = true)
	@PreAuthorize("@projectSecurity.canManage(#projectId)")
	public ProjectDashboardResponse getProjectDashboard(Long projectId) {

		User currentUser = currentUserService.getCurrentUser();

		Project project = projectLookupService.getProject(projectId);

		long totalMembers = projectMemberRepository.countByProject(project);

		long totalTasks = taskRepository.countByProject(project);

		long todoTasks = taskRepository.countByProjectAndStatus(project, TaskStatus.TODO);

		long inProgressTasks = taskRepository.countByProjectAndStatus(project, TaskStatus.IN_PROGRESS);

		long inReviewTasks = taskRepository.countByProjectAndStatus(project, TaskStatus.IN_REVIEW);

		long doneTasks = taskRepository.countByProjectAndStatus(project, TaskStatus.DONE);

		long overdueTasks = taskRepository.countByProjectAndDueDateBeforeAndStatusNot(project, LocalDate.now(),
				TaskStatus.DONE);

		long unassignedTasks = taskRepository.countByProjectAndAssignedToIsNull(project);

		log.debug("Project dashboard requested: projectId={}, requestedBy={}", projectId, currentUser.getId());

		return ProjectDashboardResponse.builder().projectId(project.getId()).projectName(project.getName())
				.totalMembers(totalMembers).totalTasks(totalTasks).todoTasks(todoTasks).inProgressTasks(inProgressTasks)
				.inReviewTasks(inReviewTasks).doneTasks(doneTasks).overdueTasks(overdueTasks)
				.unassignedTasks(unassignedTasks).build();
	}
}
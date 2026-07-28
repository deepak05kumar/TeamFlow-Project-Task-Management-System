package com.dk.service;

import java.time.LocalDate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.dk.dto.DashboardResponse;
import com.dk.entity.TaskStatus;
import com.dk.entity.User;
import com.dk.repository.ProjectMemberRepository;
import com.dk.repository.TaskRepository;
import com.dk.security.CurrentUserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DashboardService {

	private static final Logger log = LoggerFactory.getLogger(DashboardService.class);

	private final CurrentUserService currentUserService;
	private final ProjectMemberRepository projectMemberRepository;
	private final TaskRepository taskRepository;

	public DashboardResponse getDashboard() {

		User currentUser = currentUserService.getCurrentUser();

		DashboardResponse response = DashboardResponse.builder()

				.totalProjects(projectMemberRepository.countByUser(currentUser))

				.totalAssignedTasks(taskRepository.countByAssignedTo(currentUser))

				.todoTasks(taskRepository.countByAssignedToAndStatus(currentUser, TaskStatus.TODO))

				.inProgressTasks(taskRepository.countByAssignedToAndStatus(currentUser, TaskStatus.IN_PROGRESS))

				.inReviewTasks(taskRepository.countByAssignedToAndStatus(currentUser, TaskStatus.IN_REVIEW))

				.doneTasks(taskRepository.countByAssignedToAndStatus(currentUser, TaskStatus.DONE))

				.overdueTasks(taskRepository.countByAssignedToAndDueDateBeforeAndStatusNot(currentUser, LocalDate.now(),
						TaskStatus.DONE))

				.build();

		log.debug("Personal dashboard requested: userId={}", currentUser.getId());

		return response;
	}

}
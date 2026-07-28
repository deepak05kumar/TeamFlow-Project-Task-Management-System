package com.dk.service;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dk.dto.ProjectRequest;
import com.dk.dto.ProjectResponse;
import com.dk.entity.Project;
import com.dk.entity.ProjectMember;
import com.dk.entity.ProjectRole;
import com.dk.entity.Task;
import com.dk.entity.User;
import com.dk.mapper.ProjectMapper;
import com.dk.repository.ProjectMemberRepository;
import com.dk.repository.ProjectRepository;
import com.dk.repository.TaskActivityRepository;
import com.dk.repository.TaskCommentRepository;
import com.dk.repository.TaskRepository;
import com.dk.security.CurrentUserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProjectService {

	private final ProjectRepository projectRepository;
	private final ProjectMemberRepository projectMemberRepository;
	private final CurrentUserService currentUserService;
	private final TaskRepository taskRepository;
	private final TaskActivityRepository taskActivityRepository;
	private final TaskCommentRepository taskCommentRepository;

	private final ProjectMapper projectMapper;
	private final ProjectLookupService projectLookupService;

	@Transactional
	public ProjectResponse createProject(ProjectRequest request) {

		User currentUser = currentUserService.getCurrentUser();

		log.info("Project creation requested: userId={}, name={}", currentUser.getId(), request.getName());

		Project project = Project.builder().name(request.getName()).description(request.getDescription())
				.createdBy(currentUser).build();

		Project savedProject = projectRepository.save(project);
		ProjectMember owner = ProjectMember.builder().project(savedProject).user(currentUser)
				.projectRole(ProjectRole.OWNER).build();

		projectMemberRepository.save(owner);

		log.info("Project created: projectId={}, ownerId={}", savedProject.getId(), currentUser.getId());

		return projectMapper.toResponse(savedProject);
	}

	public List<ProjectResponse> getMyProjects() {

		User currentUser = currentUserService.getCurrentUser();

		return projectMemberRepository.findByUser(currentUser).stream().map(ProjectMember::getProject)
				.map(projectMapper::toResponse).toList();
	}

	@PreAuthorize("@projectSecurity.isMember(#id)")
	public ProjectResponse getProjectById(Long id) {

		Project project = getProject(id);

		log.debug("Project accessed: projectId={}", id);

		return projectMapper.toResponse(project);
	}

	@Transactional
	@PreAuthorize("@projectSecurity.canManage(#id)")
	public ProjectResponse updateProject(Long id, ProjectRequest request) {

		User currentUser = currentUserService.getCurrentUser();

		Project project = getProject(id);

		project.setName(request.getName());
		project.setDescription(request.getDescription());

		Project updatedProject = projectRepository.save(project);

		log.info("Project updated: projectId={}, updatedBy={}", id, currentUser.getId());

		return projectMapper.toResponse(updatedProject);
	}

	@Transactional
	@PreAuthorize("@projectSecurity.isOwner(#id)")
	public void deleteProject(Long id) {

		User currentUser = currentUserService.getCurrentUser();

		Project project = getProject(id);

		log.info("Project deletion requested: projectId={}, deletedBy={}", id, currentUser.getId());

		List<Task> tasks = taskRepository.findByProject(project);

		for (Task task : tasks) {

			taskCommentRepository.deleteByTask(task);

			taskActivityRepository.deleteByTask(task);
		}

		taskRepository.deleteAll(tasks);

		List<ProjectMember> members = projectMemberRepository.findByProject(project);

		projectMemberRepository.deleteAll(members);

		projectRepository.delete(project);

		log.info("Project deleted successfully: projectId={}, deletedBy={}, deletedTasks={}, deletedMembers={}", id,
				currentUser.getId(), tasks.size(), members.size());
	}

	private Project getProject(Long projectId) {

		return projectLookupService.getProject(projectId);

	}
}

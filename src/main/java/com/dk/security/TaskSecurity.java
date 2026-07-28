package com.dk.security;

import org.springframework.stereotype.Component;

import com.dk.entity.Project;
import com.dk.entity.ProjectMember;
import com.dk.entity.ProjectRole;
import com.dk.entity.Task;
import com.dk.entity.User;
import com.dk.repository.ProjectMemberRepository;
import com.dk.repository.ProjectRepository;
import com.dk.repository.TaskRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component("taskSecurity")
@RequiredArgsConstructor
@Slf4j
public class TaskSecurity {

	private final TaskRepository taskRepository;
	private final ProjectRepository projectRepository;
	private final ProjectMemberRepository projectMemberRepository;
	private final CurrentUserService currentUserService;

	public boolean canUpdateStatus(Long projectId, Long taskId) {

		User currentUser = currentUserService.getCurrentUser();

		Project project = projectRepository.findById(projectId).orElse(null);

		if (project == null) {
			return false;
		}

		Task task = taskRepository.findById(taskId).orElse(null);

		if (task == null) {
			return false;
		}

		if (!task.getProject().getId().equals(projectId)) {

			return false;
		}

		ProjectMember membership = projectMemberRepository.findByProjectAndUser(project, currentUser).orElse(null);

		if (membership == null) {

			log.warn("Task status update denied: userId={}, projectId={}, taskId={}, reason=not-project-member",
					currentUser.getId(), projectId, taskId);

			return false;
		}

		ProjectRole role = membership.getProjectRole();

		if (role == ProjectRole.OWNER) {
			return true;
		}

		if (role == ProjectRole.MANAGER) {
			return true;
		}

		if (role == ProjectRole.MEMBER) {

			User assignedUser = task.getAssignedTo();

			boolean allowed = assignedUser != null && assignedUser.getId().equals(currentUser.getId());

			if (!allowed) {

				log.warn("Task status update denied: userId={}, projectId={}, taskId={}, role={}, assignedTo={}",
						currentUser.getId(), projectId, taskId, role,
						assignedUser != null ? assignedUser.getId() : null);
			}

			return allowed;
		}

		return false;
	}
}
package com.dk.security;

import org.springframework.stereotype.Component;

import com.dk.entity.Project;
import com.dk.entity.ProjectMember;
import com.dk.entity.ProjectRole;
import com.dk.entity.User;
import com.dk.repository.ProjectMemberRepository;
import com.dk.repository.ProjectRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component("projectSecurity")
@RequiredArgsConstructor
@Slf4j
public class ProjectSecurity {

	private final ProjectRepository projectRepository;
	private final ProjectMemberRepository projectMemberRepository;
	private final CurrentUserService currentUserService;

	public boolean isMember(Long projectId) {

		User currentUser = currentUserService.getCurrentUser();

		Project project = projectRepository.findById(projectId).orElse(null);

		if (project == null) {
			return false;
		}

		boolean allowed = projectMemberRepository.existsByProjectAndUser(project, currentUser);

		if (!allowed) {
			log.warn("Project access denied: projectId={}, userId={}", projectId, currentUser.getId());
		}

		return allowed;
	}

	public boolean canManage(Long projectId) {

		User currentUser = currentUserService.getCurrentUser();

		ProjectMember membership = getMembership(projectId, currentUser);

		if (membership == null) {
			return false;
		}

		ProjectRole role = membership.getProjectRole();

		boolean allowed = role == ProjectRole.OWNER || role == ProjectRole.MANAGER;

		if (!allowed) {
			log.warn("Project management denied: projectId={}, userId={}, role={}", projectId, currentUser.getId(),
					role);
		}

		return allowed;
	}

	public boolean isOwner(Long projectId) {

		User currentUser = currentUserService.getCurrentUser();

		ProjectMember membership = getMembership(projectId, currentUser);

		if (membership == null) {
			return false;
		}

		boolean allowed = membership.getProjectRole() == ProjectRole.OWNER;

		if (!allowed) {
			log.warn("Project owner permission denied: projectId={}, userId={}, role={}", projectId,
					currentUser.getId(), membership.getProjectRole());
		}

		return allowed;
	}

	private ProjectMember getMembership(Long projectId, User user) {

		Project project = projectRepository.findById(projectId).orElse(null);

		if (project == null) {
			return null;
		}

		return projectMemberRepository.findByProjectAndUser(project, user).orElse(null);
	}
}

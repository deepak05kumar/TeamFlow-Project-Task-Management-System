
package com.dk.service;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dk.dto.AddProjectMemberRequest;
import com.dk.dto.ProjectMemberResponse;
import com.dk.dto.UpdateProjectMemberRoleRequest;
import com.dk.entity.Project;
import com.dk.entity.ProjectMember;
import com.dk.entity.ProjectRole;
import com.dk.entity.Task;
import com.dk.entity.User;
import com.dk.exception.DuplicateResourceException;
import com.dk.exception.ResourceNotFoundException;
import com.dk.exception.UnauthorizedAccessException;
import com.dk.mapper.ProjectMemberMapper;
import com.dk.repository.ProjectMemberRepository;
import com.dk.repository.TaskRepository;
import com.dk.repository.UserRepository;
import com.dk.security.CurrentUserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProjectMemberService {

	private final ProjectMemberRepository projectMemberRepository;
	private final UserRepository userRepository;
	private final CurrentUserService currentUserService;
	private final TaskRepository taskRepository;
	private final ProjectMemberMapper projectMemberMapper;
	private final ProjectLookupService projectLookupService;

	@Transactional
	@PreAuthorize("@projectSecurity.isOwner(#projectId)")
	public ProjectMemberResponse addMember(Long projectId, AddProjectMemberRequest request) {

		User currentUser = currentUserService.getCurrentUser();

		Project project = getProject(projectId);

		if (request.getProjectRole() == ProjectRole.OWNER) {

			log.warn("OWNER role assignment rejected: projectId={}, requestedBy={}", projectId, currentUser.getId());

			throw new UnauthorizedAccessException("Cannot assign OWNER role");
		}

		User userToAdd = userRepository.findByEmail(request.getEmail())
				.orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + request.getEmail()));

		if (projectMemberRepository.existsByProjectAndUser(project, userToAdd)) {

			throw new DuplicateResourceException("User is already a member of this project");
		}

		ProjectMember member = ProjectMember.builder().project(project).user(userToAdd)
				.projectRole(request.getProjectRole()).build();

		ProjectMember savedMember = projectMemberRepository.save(member);

		log.info("Project member added: projectId={}, userId={}, role={}, addedBy={}", projectId, userToAdd.getId(),
				request.getProjectRole(), currentUser.getId());

		return projectMemberMapper.toResponse(savedMember);
	}

	@PreAuthorize("@projectSecurity.isMember(#projectId)")
	public List<ProjectMemberResponse> getMembers(Long projectId) {

		Project project = getProject(projectId);

		return projectMemberRepository.findByProject(project).stream().map(projectMemberMapper::toResponse).toList();
	}

	@Transactional
	@PreAuthorize("@projectSecurity.isOwner(#projectId)")
	public ProjectMemberResponse updateMemberRole(Long projectId, Long memberId,
			UpdateProjectMemberRoleRequest request) {

		User currentUser = currentUserService.getCurrentUser();

		Project project = getProject(projectId);

		ProjectMember currentMembership = getMembership(project, currentUser);

		if (currentMembership.getProjectRole() != ProjectRole.OWNER) {

			log.warn("Member role update forbidden: projectId={}, userId={}, role={}", projectId, currentUser.getId(),
					currentMembership.getProjectRole());

			throw new UnauthorizedAccessException("Only project owner can change member roles");
		}

		ProjectMember member = projectMemberRepository.findById(memberId)
				.orElseThrow(() -> new ResourceNotFoundException("Project member not found with id: " + memberId));

		if (!member.getProject().getId().equals(projectId)) {

			throw new ResourceNotFoundException("Project member not found in project: " + projectId);
		}

		if (request.getProjectRole() == ProjectRole.OWNER) {

			throw new UnauthorizedAccessException("OWNER role cannot be assigned");
		}

		if (member.getProjectRole() == ProjectRole.OWNER) {

			throw new UnauthorizedAccessException("Project owner role cannot be changed");
		}

		ProjectRole oldRole = member.getProjectRole();

		member.setProjectRole(request.getProjectRole());

		ProjectMember updatedMember = projectMemberRepository.save(member);

		log.info("Project member role changed: projectId={}, memberUserId={}, oldRole={}, newRole={}, changedBy={}",
				projectId, member.getUser().getId(), oldRole, request.getProjectRole(), currentUser.getId());

		return projectMemberMapper.toResponse(updatedMember);
	}

	@Transactional
	@PreAuthorize("@projectSecurity.isOwner(#projectId)")
	public void removeMember(Long projectId, Long memberId) {

		User currentUser = currentUserService.getCurrentUser();

		Project project = getProject(projectId);

		ProjectMember currentMembership = getMembership(project, currentUser);

		if (currentMembership.getProjectRole() != ProjectRole.OWNER) {

			log.warn("Remove member forbidden: projectId={}, requestedBy={}", projectId, currentUser.getId());

			throw new UnauthorizedAccessException("Only project owner can remove members");
		}

		ProjectMember member = projectMemberRepository.findById(memberId)
				.orElseThrow(() -> new ResourceNotFoundException("Project member not found with id: " + memberId));

		if (!member.getProject().getId().equals(projectId)) {

			throw new ResourceNotFoundException("Project member not found in project: " + projectId);
		}

		if (member.getProjectRole() == ProjectRole.OWNER) {

			throw new UnauthorizedAccessException("Project owner cannot be removed");
		}

		User memberUser = member.getUser();

		List<Task> assignedTasks = taskRepository.findByProjectAndAssignedTo(project, memberUser);

		for (Task task : assignedTasks) {
			task.setAssignedTo(null);
		}

		taskRepository.saveAll(assignedTasks);

		projectMemberRepository.delete(member);

		log.info("Project member removed: projectId={}, removedUserId={}, removedBy={}, unassignedTasks={}", projectId,
				memberUser.getId(), currentUser.getId(), assignedTasks.size());
	}

	private Project getProject(Long projectId) {

		return projectLookupService.getProject(projectId);
	}

	private ProjectMember getMembership(Project project, User user) {

		return projectMemberRepository.findByProjectAndUser(project, user).orElseThrow(() -> {

			log.warn("Project access forbidden: userId={}, projectId={}", user.getId(), project.getId());

			return new UnauthorizedAccessException("You are not a member of this project");
		});
	}
}

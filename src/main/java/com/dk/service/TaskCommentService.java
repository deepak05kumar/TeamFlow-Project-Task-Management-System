package com.dk.service;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dk.dto.TaskCommentRequest;
import com.dk.dto.TaskCommentResponse;
import com.dk.entity.Project;
import com.dk.entity.Task;
import com.dk.entity.TaskComment;
import com.dk.entity.User;
import com.dk.exception.ResourceNotFoundException;
import com.dk.exception.UnauthorizedAccessException;
import com.dk.repository.TaskCommentRepository;
import com.dk.security.CurrentUserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class TaskCommentService {

	private final TaskCommentRepository taskCommentRepository;
	private final CurrentUserService currentUserService;
	private final ProjectLookupService projectLookupService;
	private final TaskLookupService taskLookupService;

	@Transactional
	@PreAuthorize("@projectSecurity.isMember(#projectId)")
	public TaskCommentResponse addComment(Long projectId, Long taskId, TaskCommentRequest request) {

		User currentUser = currentUserService.getCurrentUser();

		Task task = getTaskFromProject(projectId, taskId);

		TaskComment taskComment = TaskComment.builder().task(task).user(currentUser).comment(request.getComment())
				.build();

		TaskComment savedComment = taskCommentRepository.save(taskComment);

		log.info("Task comment added: commentId={}, taskId={}, projectId={}, userId={}", savedComment.getId(), taskId,
				projectId, currentUser.getId());

		return mapToResponse(savedComment);
	}

	@Transactional(readOnly = true)
	@PreAuthorize("@projectSecurity.isMember(#projectId)")
	public List<TaskCommentResponse> getComments(Long projectId, Long taskId) {

		Task task = getTaskFromProject(projectId, taskId);

		return taskCommentRepository.findByTaskOrderByCreatedAtAsc(task).stream().map(this::mapToResponse).toList();
	}

	@Transactional
	@PreAuthorize("@projectSecurity.isMember(#projectId)")
	public TaskCommentResponse updateComment(Long projectId, Long taskId, Long commentId, TaskCommentRequest request) {

		User currentUser = currentUserService.getCurrentUser();

		Task task = getTaskFromProject(projectId, taskId);

		TaskComment comment = getComment(task, commentId);

		if (!comment.getUser().getId().equals(currentUser.getId())) {

			log.warn("Comment update forbidden: commentId={}, userId={}, commentOwnerId={}", commentId,
					currentUser.getId(), comment.getUser().getId());

			throw new UnauthorizedAccessException("You can only update your own comment");
		}

		comment.setComment(request.getComment());

		TaskComment updatedComment = taskCommentRepository.save(comment);

		log.info("Task comment updated: commentId={}, taskId={}, updatedBy={}", commentId, taskId, currentUser.getId());

		return mapToResponse(updatedComment);
	}

	@Transactional
	@PreAuthorize("@projectSecurity.isMember(#projectId)")
	public void deleteComment(Long projectId, Long taskId, Long commentId) {

		User currentUser = currentUserService.getCurrentUser();

		Task task = getTaskFromProject(projectId, taskId);

		TaskComment comment = getComment(task, commentId);

		if (!comment.getUser().getId().equals(currentUser.getId())) {

			log.warn("Comment delete forbidden: commentId={}, userId={}, commentOwnerId={}", commentId,
					currentUser.getId(), comment.getUser().getId());

			throw new UnauthorizedAccessException("You can only delete your own comment");
		}

		taskCommentRepository.delete(comment);

		log.info("Task comment deleted: commentId={}, taskId={}, deletedBy={}", commentId, taskId, currentUser.getId());
	}

	private Task getTaskFromProject(Long projectId, Long taskId) {

		Project project = projectLookupService.getProject(projectId);

		Task task = taskLookupService.getTask(taskId);

		if (!task.getProject().getId().equals(project.getId())) {

			throw new ResourceNotFoundException("Task not found in project: " + projectId);
		}

		return task;
	}

	private TaskComment getComment(Task task, Long commentId) {

		return taskCommentRepository.findByIdAndTask(commentId, task)
				.orElseThrow(() -> new ResourceNotFoundException("Comment not found with id: " + commentId));
	}

	private TaskCommentResponse mapToResponse(TaskComment comment) {

		return TaskCommentResponse.builder().id(comment.getId()).taskId(comment.getTask().getId())
				.userId(comment.getUser().getId()).userName(comment.getUser().getName()).comment(comment.getComment())
				.createdAt(comment.getCreatedAt()).updatedAt(comment.getUpdatedAt()).build();
	}
}
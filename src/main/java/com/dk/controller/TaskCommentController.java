package com.dk.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dk.dto.TaskCommentRequest;
import com.dk.dto.TaskCommentResponse;
import com.dk.service.TaskCommentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/projects/{projectId}/tasks/{taskId}/comments")
@RequiredArgsConstructor
public class TaskCommentController {

	private final TaskCommentService taskCommentService;

	@PostMapping
	public ResponseEntity<TaskCommentResponse> addComment(@PathVariable Long projectId, @PathVariable Long taskId,
			@Valid @RequestBody TaskCommentRequest request) {

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(taskCommentService.addComment(projectId, taskId, request));
	}

	@GetMapping
	public ResponseEntity<List<TaskCommentResponse>> getComments(@PathVariable Long projectId,
			@PathVariable Long taskId) {

		return ResponseEntity.ok(taskCommentService.getComments(projectId, taskId));
	}

	@PutMapping("/{commentId}")
	public ResponseEntity<TaskCommentResponse> updateComment(@PathVariable Long projectId, @PathVariable Long taskId,
			@PathVariable Long commentId, @Valid @RequestBody TaskCommentRequest request) {

		return ResponseEntity.ok(taskCommentService.updateComment(projectId, taskId, commentId, request));
	}

	@DeleteMapping("/{commentId}")
	public ResponseEntity<Void> deleteComment(@PathVariable Long projectId, @PathVariable Long taskId,
			@PathVariable Long commentId) {

		taskCommentService.deleteComment(projectId, taskId, commentId);

		return ResponseEntity.noContent().build();
	}
}
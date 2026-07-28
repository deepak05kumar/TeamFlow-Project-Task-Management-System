package com.dk.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dk.dto.CreateTaskRequest;
import com.dk.dto.PagedResponse;
import com.dk.dto.TaskActivityResponse;
import com.dk.dto.TaskResponse;
import com.dk.dto.UpdateTaskRequest;
import com.dk.dto.UpdateTaskStatusRequest;
import com.dk.entity.TaskPriority;
import com.dk.entity.TaskStatus;
import com.dk.service.TaskService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/projects/{projectId}/tasks")
@RequiredArgsConstructor
public class TaskController {

	private final TaskService taskService;

	@PostMapping
	public ResponseEntity<TaskResponse> createTask(@PathVariable Long projectId,
			@Valid @RequestBody CreateTaskRequest request) {

		return ResponseEntity.status(HttpStatus.CREATED).body(taskService.createTask(projectId, request));
	}

	@GetMapping
	public ResponseEntity<PagedResponse<TaskResponse>> getProjectTasks(

			@PathVariable Long projectId,

			@RequestParam(required = false) TaskStatus status,

			@RequestParam(required = false) TaskPriority priority,

			@RequestParam(required = false) Long assignedToUserId,

			@RequestParam(required = false) String search,

			@RequestParam(defaultValue = "0") int page,

			@RequestParam(defaultValue = "10") int size,

			@RequestParam(defaultValue = "createdAt") String sortBy,

			@RequestParam(defaultValue = "desc") String sortDir) {

		return ResponseEntity.ok(taskService.getProjectTasks(projectId, status, priority, assignedToUserId, search,
				page, size, sortBy, sortDir));
	}

	@GetMapping("/{taskId}")
	public ResponseEntity<TaskResponse> getTaskById(@PathVariable Long projectId, @PathVariable Long taskId) {

		return ResponseEntity.ok(taskService.getTaskById(projectId, taskId));
	}

	@PutMapping("/{taskId}")
	public ResponseEntity<TaskResponse> updateTask(@PathVariable Long projectId, @PathVariable Long taskId,
			@Valid @RequestBody UpdateTaskRequest request) {

		return ResponseEntity.ok(taskService.updateTask(projectId, taskId, request));
	}

	@DeleteMapping("/{taskId}")
	public ResponseEntity<Void> deleteTask(@PathVariable Long projectId, @PathVariable Long taskId) {

		taskService.deleteTask(projectId, taskId);

		return ResponseEntity.noContent().build();
	}

	@PatchMapping("/{taskId}/status")
	public ResponseEntity<TaskResponse> updateTaskStatus(@PathVariable Long projectId, @PathVariable Long taskId,
			@Valid @RequestBody UpdateTaskStatusRequest request) {

		return ResponseEntity.ok(taskService.updateTaskStatus(projectId, taskId, request));
	}

	@GetMapping("/{taskId}/activities")
	public ResponseEntity<List<TaskActivityResponse>> getTaskActivities(@PathVariable Long projectId,
			@PathVariable Long taskId) {

		return ResponseEntity.ok(taskService.getTaskActivities(projectId, taskId));
	}
}

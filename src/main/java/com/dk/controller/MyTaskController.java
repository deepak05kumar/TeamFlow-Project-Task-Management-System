package com.dk.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dk.dto.PagedResponse;
import com.dk.dto.TaskResponse;
import com.dk.service.MyTaskService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class MyTaskController {

	private final MyTaskService myTaskService;

	@GetMapping("/my")
	public ResponseEntity<PagedResponse<TaskResponse>> getMyTasks(

			@RequestParam(defaultValue = "0") int page,

			@RequestParam(defaultValue = "10") int size,

			@RequestParam(defaultValue = "createdAt") String sortBy,

			@RequestParam(defaultValue = "desc") String sortDir) {

		return ResponseEntity.ok(myTaskService.getMyTasks(page, size, sortBy, sortDir));
	}

	@GetMapping("/my/overdue")
	public ResponseEntity<List<TaskResponse>> getMyOverdueTasks() {

		return ResponseEntity.ok(myTaskService.getMyOverdueTasks());
	}

	@GetMapping("/my/due-soon")
	public ResponseEntity<List<TaskResponse>> getMyDueSoonTasks() {

		return ResponseEntity.ok(myTaskService.getMyDueSoonTasks());
	}
}

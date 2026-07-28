package com.dk.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dk.dto.ProjectDashboardResponse;
import com.dk.service.ProjectDashboardService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/projects/{projectId}/dashboard")
@RequiredArgsConstructor
public class ProjectDashboardController {

	private final ProjectDashboardService projectDashboardService;

	@GetMapping
	public ResponseEntity<ProjectDashboardResponse> getProjectDashboard(@PathVariable Long projectId) {

		return ResponseEntity.ok(projectDashboardService.getProjectDashboard(projectId));
	}
}
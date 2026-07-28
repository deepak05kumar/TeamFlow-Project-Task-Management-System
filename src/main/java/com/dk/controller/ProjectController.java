package com.dk.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.dk.dto.ProjectRequest;
import com.dk.dto.ProjectResponse;
import com.dk.service.ProjectService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

	private final ProjectService projectService;

	@PostMapping
	public ResponseEntity<ProjectResponse> createProject(@Valid @RequestBody ProjectRequest request) {

		ProjectResponse response = projectService.createProject(request);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping
	public ResponseEntity<List<ProjectResponse>> getMyProjects() {

		return ResponseEntity.ok(projectService.getMyProjects());
	}

	@GetMapping("/{id}")
	public ResponseEntity<ProjectResponse> getProjectById(@PathVariable Long id) {

		return ResponseEntity.ok(projectService.getProjectById(id));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ProjectResponse> updateProject(@PathVariable Long id,
			@Valid @RequestBody ProjectRequest request) {

		return ResponseEntity.ok(projectService.updateProject(id, request));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteProject(@PathVariable Long id) {

		projectService.deleteProject(id);

		return ResponseEntity.noContent().build();
	}
}

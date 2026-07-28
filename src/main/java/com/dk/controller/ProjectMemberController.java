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

import com.dk.dto.AddProjectMemberRequest;
import com.dk.dto.ProjectMemberResponse;
import com.dk.dto.UpdateProjectMemberRoleRequest;
import com.dk.service.ProjectMemberService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/projects/{projectId}/members")
@RequiredArgsConstructor
public class ProjectMemberController {

	private final ProjectMemberService projectMemberService;

	@PostMapping
	public ResponseEntity<ProjectMemberResponse> addMember(@PathVariable Long projectId,
			@Valid @RequestBody AddProjectMemberRequest request) {

		return ResponseEntity.status(HttpStatus.CREATED).body(projectMemberService.addMember(projectId, request));
	}

	@GetMapping
	public ResponseEntity<List<ProjectMemberResponse>> getMembers(@PathVariable Long projectId) {

		return ResponseEntity.ok(projectMemberService.getMembers(projectId));
	}

	@PutMapping("/{memberId}/role")
	public ResponseEntity<ProjectMemberResponse> updateMemberRole(@PathVariable Long projectId,
			@PathVariable Long memberId, @Valid @RequestBody UpdateProjectMemberRoleRequest request) {

		return ResponseEntity.ok(projectMemberService.updateMemberRole(projectId, memberId, request));
	}

	@DeleteMapping("/{memberId}")
	public ResponseEntity<Void> removeMember(@PathVariable Long projectId, @PathVariable Long memberId) {

		projectMemberService.removeMember(projectId, memberId);

		return ResponseEntity.noContent().build();
	}
}

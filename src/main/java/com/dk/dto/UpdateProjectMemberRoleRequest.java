package com.dk.dto;

import com.dk.entity.ProjectRole;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateProjectMemberRoleRequest {

	@NotNull(message = "Project role is required")
	private ProjectRole projectRole;
}
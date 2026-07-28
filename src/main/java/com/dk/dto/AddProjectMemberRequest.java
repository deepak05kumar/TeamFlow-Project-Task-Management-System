package com.dk.dto;

import com.dk.entity.ProjectRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddProjectMemberRequest {

	@Email(message = "Invalid email format")
	@NotNull(message = "Email is required")
	private String email;

	@NotNull(message = "Project role is required")
	private ProjectRole projectRole;
}

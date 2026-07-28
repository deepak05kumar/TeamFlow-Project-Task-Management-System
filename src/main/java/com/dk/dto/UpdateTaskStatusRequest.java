package com.dk.dto;

import com.dk.entity.TaskStatus;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateTaskStatusRequest {

	@NotNull(message = "Task status is required")
	private TaskStatus status;
}
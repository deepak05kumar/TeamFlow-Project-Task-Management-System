package com.dk.dto;

import java.time.LocalDate;

import com.dk.entity.TaskPriority;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateTaskRequest {

	@NotBlank(message = "Task title is required")
	@Size(max = 200, message = "Task title cannot exceed 200 characters")
	private String title;

	@Size(max = 2000, message = "Description cannot exceed 2000 characters")
	private String description;

	@NotNull(message = "Task priority is required")
	private TaskPriority priority;

	private Long assignedToUserId;

	private LocalDate dueDate;
}
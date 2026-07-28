package com.dk.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.dk.entity.TaskPriority;
import com.dk.entity.TaskStatus;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class TaskResponse {

	private Long id;

	private String title;

	private String description;

	private TaskStatus status;

	private TaskPriority priority;

	private Long projectId;

	private Long assignedToUserId;

	private String assignedToName;

	private Long createdByUserId;

	private String createdByName;

	private LocalDate dueDate;

	private LocalDateTime createdAt;

	private LocalDateTime updatedAt;
}
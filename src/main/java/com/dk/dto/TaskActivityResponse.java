package com.dk.dto;

import java.time.LocalDateTime;

import com.dk.entity.TaskActivityType;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class TaskActivityResponse {

	private Long id;

	private Long taskId;

	private TaskActivityType activityType;

	private Long performedByUserId;

	private String performedByName;

	private String oldValue;

	private String newValue;

	private String description;

	private LocalDateTime createdAt;
}
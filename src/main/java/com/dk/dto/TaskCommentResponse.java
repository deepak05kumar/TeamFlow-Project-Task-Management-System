package com.dk.dto;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class TaskCommentResponse {

	private Long id;

	private Long taskId;

	private Long userId;

	private String userName;

	private String comment;

	private LocalDateTime createdAt;

	private LocalDateTime updatedAt;
}
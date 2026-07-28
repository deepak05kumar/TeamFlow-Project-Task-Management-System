package com.dk.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskCommentRequest {

	@NotBlank(message = "Comment is required")
	@Size(max = 2000, message = "Comment cannot exceed 2000 characters")
	private String comment;
}
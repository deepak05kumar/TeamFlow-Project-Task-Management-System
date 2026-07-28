package com.dk.mapper;

import org.springframework.stereotype.Component;

import com.dk.dto.TaskResponse;
import com.dk.entity.Task;
import com.dk.entity.User;

@Component
public class TaskMapper {

	public TaskResponse toResponse(Task task) {

		if (task == null) {
			return null;
		}

		User assignedUser = task.getAssignedTo();

		return TaskResponse.builder().id(task.getId()).title(task.getTitle()).description(task.getDescription())
				.status(task.getStatus()).priority(task.getPriority()).projectId(task.getProject().getId())

				.assignedToUserId(assignedUser != null ? assignedUser.getId() : null)

				.assignedToName(assignedUser != null ? assignedUser.getName() : null)

				.createdByUserId(task.getCreatedBy().getId())

				.createdByName(task.getCreatedBy().getName())

				.dueDate(task.getDueDate()).createdAt(task.getCreatedAt()).updatedAt(task.getUpdatedAt()).build();
	}
}
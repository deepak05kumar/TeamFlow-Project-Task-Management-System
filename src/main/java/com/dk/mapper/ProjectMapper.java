package com.dk.mapper;

import org.springframework.stereotype.Component;

import com.dk.dto.ProjectResponse;
import com.dk.entity.Project;

@Component
public class ProjectMapper {

	public ProjectResponse toResponse(Project project) {

		if (project == null) {
			return null;
		}

		return ProjectResponse.builder().id(project.getId()).name(project.getName())
				.description(project.getDescription()).createdById(project.getCreatedBy().getId())
				.createdByName(project.getCreatedBy().getName()).createdAt(project.getCreatedAt())
				.updatedAt(project.getUpdatedAt()).build();
	}
}
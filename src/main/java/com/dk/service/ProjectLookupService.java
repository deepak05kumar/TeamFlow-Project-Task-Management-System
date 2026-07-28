package com.dk.service;

import org.springframework.stereotype.Service;

import com.dk.entity.Project;
import com.dk.exception.ResourceNotFoundException;
import com.dk.repository.ProjectRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProjectLookupService {

	private final ProjectRepository projectRepository;

	public Project getProject(Long projectId) {

		return projectRepository.findById(projectId)
				.orElseThrow(() -> new ResourceNotFoundException("Project not found"));
	}
}
package com.dk.service;

import org.springframework.stereotype.Service;

import com.dk.entity.Task;
import com.dk.exception.ResourceNotFoundException;
import com.dk.repository.TaskRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskLookupService {

	private final TaskRepository taskRepository;

	public Task getTask(Long taskId) {

		return taskRepository.findById(taskId).orElseThrow(() -> new ResourceNotFoundException("Task not found"));
	}
}

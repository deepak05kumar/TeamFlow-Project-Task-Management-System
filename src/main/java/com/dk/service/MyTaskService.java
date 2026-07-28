package com.dk.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dk.dto.PagedResponse;
import com.dk.dto.TaskResponse;
import com.dk.entity.Task;
import com.dk.entity.TaskStatus;
import com.dk.entity.User;
import com.dk.mapper.TaskMapper;
import com.dk.repository.TaskRepository;
import com.dk.security.CurrentUserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class MyTaskService {

	private final TaskRepository taskRepository;
	private final CurrentUserService currentUserService;
	private final TaskMapper taskMapper;

	@Transactional(readOnly = true)
	public PagedResponse<TaskResponse> getMyTasks(int page, int size, String sortBy, String sortDir) {

		User currentUser = currentUserService.getCurrentUser();

		if (page < 0) {
			page = 0;
		}

		if (size < 1) {
			size = 10;
		}

		if (size > 100) {
			size = 100;
		}

		List<String> allowedSortFields = List.of("createdAt", "updatedAt", "dueDate", "priority", "status", "title");

		if (!allowedSortFields.contains(sortBy)) {
			sortBy = "createdAt";
		}

		Sort.Direction direction = sortDir.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;

		Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));

		Page<Task> taskPage = taskRepository.findByAssignedTo(currentUser, pageable);

		log.debug("My tasks requested: userId={}, page={}, size={}", currentUser.getId(), page, size);

		List<TaskResponse> content = taskPage.getContent().stream().map(taskMapper::toResponse).toList();

		return PagedResponse.<TaskResponse>builder().content(content).page(taskPage.getNumber())
				.size(taskPage.getSize()).totalElements(taskPage.getTotalElements())
				.totalPages(taskPage.getTotalPages()).first(taskPage.isFirst()).last(taskPage.isLast()).build();
	}

	@Transactional(readOnly = true)
	public List<TaskResponse> getMyOverdueTasks() {

		User currentUser = currentUserService.getCurrentUser();

		List<Task> tasks = taskRepository.findByAssignedToAndDueDateBeforeAndStatusNot(currentUser, LocalDate.now(),
				TaskStatus.DONE);

		return tasks.stream().map(taskMapper::toResponse).toList();
	}

	@Transactional(readOnly = true)
	public List<TaskResponse> getMyDueSoonTasks() {

		User currentUser = currentUserService.getCurrentUser();

		LocalDate today = LocalDate.now();

		LocalDate dueSoonDate = today.plusDays(3);

		List<Task> tasks = taskRepository.findByAssignedToAndDueDateBetweenAndStatusNot(currentUser, today, dueSoonDate,
				TaskStatus.DONE);

		return tasks.stream().map(taskMapper::toResponse).toList();
	}
}
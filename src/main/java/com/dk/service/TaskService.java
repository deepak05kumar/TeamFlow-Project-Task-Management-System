package com.dk.service;

import static com.dk.specification.TaskSpecification.assignedTo;
import static com.dk.specification.TaskSpecification.containsKeyword;
import static com.dk.specification.TaskSpecification.hasPriority;
import static com.dk.specification.TaskSpecification.hasProjectId;
import static com.dk.specification.TaskSpecification.hasStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dk.dto.CreateTaskRequest;
import com.dk.dto.PagedResponse;
import com.dk.dto.TaskActivityResponse;
import com.dk.dto.TaskResponse;
import com.dk.dto.UpdateTaskRequest;
import com.dk.dto.UpdateTaskStatusRequest;
import com.dk.entity.Project;
import com.dk.entity.Task;
import com.dk.entity.TaskActivity;
import com.dk.entity.TaskActivityType;
import com.dk.entity.TaskPriority;
import com.dk.entity.TaskStatus;
import com.dk.entity.User;
import com.dk.exception.BadRequestException;
import com.dk.exception.InvalidTaskStatusException;
import com.dk.exception.ResourceNotFoundException;
import com.dk.exception.UnauthorizedAccessException;
import com.dk.mapper.TaskMapper;
import com.dk.repository.ProjectMemberRepository;
import com.dk.repository.TaskActivityRepository;
import com.dk.repository.TaskCommentRepository;
import com.dk.repository.TaskRepository;
import com.dk.repository.UserRepository;
import com.dk.security.CurrentUserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class TaskService {

	private final ProjectMemberRepository projectMemberRepository;
	private final UserRepository userRepository;
	private final CurrentUserService currentUserService;
	private final TaskRepository taskRepository;
	private final TaskActivityRepository taskActivityRepository;
	private final TaskCommentRepository taskCommentRepository;
	private final TaskMapper taskMapper;
	private final ProjectLookupService projectLookupService;
	private final TaskLookupService taskLookupService;

	@Transactional
	@PreAuthorize("@projectSecurity.canManage(#projectId)")
	public TaskResponse createTask(Long projectId, CreateTaskRequest request) {

		User currentUser = currentUserService.getCurrentUser();

		log.info("Task creation authenticated user: userId={}, name={}, email={}", currentUser.getId(),
				currentUser.getName(), currentUser.getEmail());

		Project project = getProject(projectId);

		User assignedUser = null;

		if (request.getAssignedToUserId() != null) {

			assignedUser = getProjectMemberUser(project, request.getAssignedToUserId());
		}

		validateDueDate(request.getDueDate());

		Task task = Task.builder().title(request.getTitle()).description(request.getDescription())
				.status(TaskStatus.TODO).priority(request.getPriority()).project(project).assignedTo(assignedUser)
				.createdBy(currentUser).dueDate(request.getDueDate()).build();

		Task savedTask = taskRepository.save(task);

		recordActivity(savedTask, currentUser, TaskActivityType.CREATED, null, null, "Task created");

		log.info("Task created: taskId={}, projectId={}, createdBy={}, assignedTo={}", savedTask.getId(), projectId,
				currentUser.getId(), assignedUser != null ? assignedUser.getId() : null);

		return taskMapper.toResponse(savedTask);
	}

	@Transactional(readOnly = true)
	@PreAuthorize("@projectSecurity.isMember(#projectId)")
	public PagedResponse<TaskResponse> getProjectTasks(Long projectId, TaskStatus status, TaskPriority priority,
			Long assignedToUserId, String search, int page, int size, String sortBy, String sortDir) {

		getProject(projectId);

		if (page < 0) {
			page = 0;
		}

		if (size < 1) {
			size = 10;
		}

		if (size > 100) {
			size = 100;
		}

		List<String> allowedSortFields = List.of("createdAt", "updatedAt", "dueDate", "title", "priority", "status");

		if (!allowedSortFields.contains(sortBy)) {
			sortBy = "createdAt";
		}

		Sort.Direction direction = sortDir.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;

		Sort sort = Sort.by(direction, sortBy);

		Pageable pageable = PageRequest.of(page, size, sort);

		Specification<Task> specification = hasProjectId(projectId).and(hasStatus(status)).and(hasPriority(priority))
				.and(assignedTo(assignedToUserId)).and(containsKeyword(search));

		Page<Task> taskPage = taskRepository.findAll(specification, pageable);
		List<TaskResponse> content = taskPage.getContent().stream().map(taskMapper::toResponse).toList();

		return PagedResponse.<TaskResponse>builder().content(content).page(taskPage.getNumber())
				.size(taskPage.getSize()).totalElements(taskPage.getTotalElements())
				.totalPages(taskPage.getTotalPages()).first(taskPage.isFirst()).last(taskPage.isLast()).build();
	}

	@Transactional(readOnly = true)
	@PreAuthorize("@projectSecurity.isMember(#projectId)")
	public TaskResponse getTaskById(Long projectId, Long taskId) {

		Task task = getTaskFromProject(projectId, taskId);

		return taskMapper.toResponse(task);
	}

	@Transactional
	@PreAuthorize("@projectSecurity.canManage(#projectId)")
	public TaskResponse updateTask(Long projectId, Long taskId, UpdateTaskRequest request) {

		User currentUser = currentUserService.getCurrentUser();

		Task task = getTaskFromProject(projectId, taskId);

		String oldTitle = task.getTitle();

		String oldDescription = task.getDescription();

		TaskPriority oldPriority = task.getPriority();

		User oldAssignedUser = task.getAssignedTo();

		LocalDate oldDueDate = task.getDueDate();

		User assignedUser = null;

		if (request.getAssignedToUserId() != null) {

			assignedUser = getProjectMemberUser(task.getProject(), request.getAssignedToUserId());
		}

		task.setTitle(request.getTitle());
		task.setDescription(request.getDescription());
		task.setPriority(request.getPriority());
		task.setAssignedTo(assignedUser);

		validateDueDate(request.getDueDate());

		task.setDueDate(request.getDueDate());

		Task updatedTask = taskRepository.save(task);

		if (oldPriority != request.getPriority()) {

			recordActivity(updatedTask, currentUser, TaskActivityType.PRIORITY_CHANGED,
					oldPriority != null ? oldPriority.name() : null,
					request.getPriority() != null ? request.getPriority().name() : null, "Task priority changed");
		}

		Long oldAssignedId = oldAssignedUser != null ? oldAssignedUser.getId() : null;

		Long newAssignedId = assignedUser != null ? assignedUser.getId() : null;

		if (!Objects.equals(oldAssignedId, newAssignedId)) {

			recordActivity(updatedTask, currentUser, TaskActivityType.ASSIGNEE_CHANGED,

					oldAssignedUser != null ? oldAssignedUser.getName() : "Unassigned",

					assignedUser != null ? assignedUser.getName() : "Unassigned",

					"Task assignee changed");
		}

		boolean detailsChanged = !Objects.equals(oldTitle, request.getTitle())
				|| !Objects.equals(oldDescription, request.getDescription())
				|| !Objects.equals(oldDueDate, request.getDueDate());

		if (detailsChanged) {

			recordActivity(updatedTask, currentUser, TaskActivityType.UPDATED, null, null, "Task details updated");
		}

		log.info("Task updated: taskId={}, projectId={}, updatedBy={}, assignedTo={}", taskId, projectId,
				currentUser.getId(), assignedUser != null ? assignedUser.getId() : null);

		return taskMapper.toResponse(updatedTask);
	}

	@Transactional
	@PreAuthorize("@projectSecurity.canManage(#projectId)")
	public void deleteTask(Long projectId, Long taskId) {

		User currentUser = currentUserService.getCurrentUser();

		Task task = getTaskFromProject(projectId, taskId);

		log.info("Task deletion requested: taskId={}, projectId={}, deletedBy={}, title={}", taskId, projectId,
				currentUser.getId(), task.getTitle());

		taskCommentRepository.deleteByTask(task);
		taskActivityRepository.deleteByTask(task);
		taskRepository.delete(task);

		log.info("Task deleted: taskId={}, projectId={}, deletedBy={}", taskId, projectId, currentUser.getId());
	}

	private Project getProject(Long projectId) {
		return projectLookupService.getProject(projectId);
	}

	private Task getTaskFromProject(Long projectId, Long taskId) {

		Task task = taskLookupService.getTask(taskId);

		if (!task.getProject().getId().equals(projectId)) {

			log.warn("Task/project mismatch: taskId={}, requestedProjectId={}, actualProjectId={}", taskId, projectId,
					task.getProject().getId());

			throw new ResourceNotFoundException("Task not found in project: " + projectId);
		}

		return task;
	}

	private User getProjectMemberUser(Project project, Long userId) {

		User user = userRepository.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

		boolean member = projectMemberRepository.existsByProjectAndUser(project, user);

		if (!member) {

			log.warn("Task assignment rejected: projectId={}, userId={} is not a project member", project.getId(),
					userId);

			throw new UnauthorizedAccessException("Task can only be assigned to a project member");
		}

		return user;
	}

	@Transactional
	@PreAuthorize("@taskSecurity.canUpdateStatus(#projectId, #taskId)")
	public TaskResponse updateTaskStatus(Long projectId, Long taskId, UpdateTaskStatusRequest request) {

		User currentUser = currentUserService.getCurrentUser();

		Task task = getTaskFromProject(projectId, taskId);

		TaskStatus oldStatus = task.getStatus();

		TaskStatus newStatus = request.getStatus();

		validateStatusTransition(oldStatus, newStatus);

		task.setStatus(newStatus);

		Task updatedTask = taskRepository.save(task);

		recordActivity(updatedTask, currentUser, TaskActivityType.STATUS_CHANGED, oldStatus.name(), newStatus.name(),
				"Task status changed");

		log.info("Task status updated: taskId={}, projectId={}, oldStatus={}, newStatus={}, updatedBy={}", taskId,
				projectId, oldStatus, newStatus, currentUser.getId());

		return taskMapper.toResponse(updatedTask);
	}

	private void validateStatusTransition(TaskStatus currentStatus, TaskStatus newStatus) {

		if (currentStatus == newStatus) {
			throw new InvalidTaskStatusException("Task is already in status: " + currentStatus);
		}

		boolean validTransition = switch (currentStatus) {

		case TODO -> newStatus == TaskStatus.IN_PROGRESS;

		case IN_PROGRESS -> newStatus == TaskStatus.TODO || newStatus == TaskStatus.IN_REVIEW;

		case IN_REVIEW -> newStatus == TaskStatus.IN_PROGRESS || newStatus == TaskStatus.DONE;

		case DONE -> false;
		};

		if (!validTransition) {

			log.warn("Invalid task status transition: {} -> {}", currentStatus, newStatus);

			throw new InvalidTaskStatusException(
					"Invalid task status transition: " + currentStatus + " -> " + newStatus);
		}
	}

	@Transactional(readOnly = true)
	@PreAuthorize("@projectSecurity.isMember(#projectId)")
	public List<TaskActivityResponse> getTaskActivities(Long projectId, Long taskId) {

		Task task = getTaskFromProject(projectId, taskId);

		return taskActivityRepository.findByTaskOrderByCreatedAtDesc(task).stream().map(this::mapActivityToResponse)
				.toList();
	}

	private void recordActivity(Task task, User performedBy, TaskActivityType activityType, String oldValue,
			String newValue, String description) {

		TaskActivity activity = TaskActivity.builder().task(task).performedBy(performedBy).activityType(activityType)
				.oldValue(oldValue).newValue(newValue).description(description).build();

		taskActivityRepository.save(activity);

		log.info("Task activity recorded: taskId={}, type={}, performedBy={}", task.getId(), activityType,
				performedBy.getId());
	}

	private void validateDueDate(LocalDate dueDate) {

		if (dueDate != null && dueDate.isBefore(LocalDate.now())) {
			throw new BadRequestException("Due date cannot be in the past");
		}
	}

	private TaskActivityResponse mapActivityToResponse(TaskActivity activity) {

		return TaskActivityResponse.builder().id(activity.getId()).taskId(activity.getTask().getId())
				.activityType(activity.getActivityType()).performedByUserId(activity.getPerformedBy().getId())
				.performedByName(activity.getPerformedBy().getName()).oldValue(activity.getOldValue())
				.newValue(activity.getNewValue()).description(activity.getDescription())
				.createdAt(activity.getCreatedAt()).build();
	}
}
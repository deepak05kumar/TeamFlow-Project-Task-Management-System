package com.dk.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.dk.entity.Project;
import com.dk.entity.Task;
import com.dk.entity.TaskStatus;
import com.dk.entity.User;

public interface TaskRepository extends JpaRepository<Task, Long>, JpaSpecificationExecutor<Task> {

	List<Task> findByProject(Project project);

	List<Task> findByProjectAndStatus(Project project, TaskStatus status);

	List<Task> findByAssignedTo(User assignedTo);

	List<Task> findByProjectAndAssignedTo(Project project, User assignedTo);

	Page<Task> findByAssignedTo(User assignedTo, Pageable pageable);

	long countByProject(Project project);

	long countByProjectAndStatus(Project project, TaskStatus status);

	long countByProjectAndDueDateBeforeAndStatusNot(Project project, LocalDate date, TaskStatus status);

	long countByProjectAndAssignedToIsNull(Project project);

	List<Task> findByAssignedToAndDueDateBeforeAndStatusNot(User assignedTo, LocalDate date, TaskStatus status);

	List<Task> findByAssignedToAndDueDateBetweenAndStatusNot(User assignedTo, LocalDate startDate, LocalDate endDate,
			TaskStatus status);

	long countByAssignedTo(User assignedTo);

	long countByAssignedToAndStatus(User assignedTo, TaskStatus status);

	long countByAssignedToAndDueDateBeforeAndStatusNot(User assignedTo, LocalDate date, TaskStatus status);
}

package com.dk.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dk.entity.Task;
import com.dk.entity.TaskComment;

public interface TaskCommentRepository extends JpaRepository<TaskComment, Long> {

	List<TaskComment> findByTaskOrderByCreatedAtAsc(Task task);

	Optional<TaskComment> findByIdAndTask(Long id, Task task);

	void deleteByTask(Task task);
}
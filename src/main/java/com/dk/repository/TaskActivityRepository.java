package com.dk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dk.entity.Task;
import com.dk.entity.TaskActivity;

public interface TaskActivityRepository extends JpaRepository<TaskActivity, Long> {

	List<TaskActivity> findByTaskOrderByCreatedAtDesc(Task task);
	
	void deleteByTask(Task task);
}

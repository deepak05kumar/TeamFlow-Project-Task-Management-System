package com.dk.specification;

import org.springframework.data.jpa.domain.Specification;

import com.dk.entity.Task;
import com.dk.entity.TaskPriority;
import com.dk.entity.TaskStatus;

public final class TaskSpecification {

	private TaskSpecification() {
	}

	@SuppressWarnings("unused")
	public static Specification<Task> hasProjectId(Long projectId) {

		return (root, query, cb) -> cb.equal(root.get("project").get("id"), projectId);
	}

	@SuppressWarnings("unused")
	public static Specification<Task> hasStatus(TaskStatus status) {

		return (root, query, cb) -> {

			if (status == null) {
				return cb.conjunction();
			}

			return cb.equal(root.get("status"), status);
		};
	}

	@SuppressWarnings("unused")
	public static Specification<Task> hasPriority(TaskPriority priority) {

		return (root, query, cb) -> {

			if (priority == null) {
				return cb.conjunction();
			}

			return cb.equal(root.get("priority"), priority);
		};
	}

	@SuppressWarnings("unused")
	public static Specification<Task> assignedTo(Long userId) {

		return (root, query, cb) -> {

			if (userId == null) {
				return cb.conjunction();
			}

			return cb.equal(root.get("assignedTo").get("id"), userId);
		};
	}

	@SuppressWarnings("unused")
	public static Specification<Task> containsKeyword(String search) {

		return (root, query, cb) -> {

			if (search == null || search.isBlank()) {
				return cb.conjunction();
			}

			String keyword = "%" + search.toLowerCase() + "%";

			return cb.or(cb.like(cb.lower(root.get("title")), keyword),
					cb.like(cb.lower(root.get("description")), keyword));
		};
	}
}
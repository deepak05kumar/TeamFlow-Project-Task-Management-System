package com.dk.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardResponse {

	private long totalProjects;

	private long totalAssignedTasks;

	private long todoTasks;

	private long inProgressTasks;

	private long inReviewTasks;

	private long doneTasks;

	private long overdueTasks;

}
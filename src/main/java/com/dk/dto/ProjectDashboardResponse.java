package com.dk.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ProjectDashboardResponse {

    private Long projectId;
    private String projectName;

    private long totalMembers;
    private long totalTasks;

    private long todoTasks;
    private long inProgressTasks;
    private long inReviewTasks;
    private long doneTasks;

    private long overdueTasks;
    private long unassignedTasks;
}

package com.dk.dto;

import java.time.LocalDateTime;

import com.dk.entity.ProjectRole;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ProjectMemberResponse {

    private Long id;

    private Long userId;

    private String name;

    private String email;

    private ProjectRole projectRole;

    private LocalDateTime joinedAt;
}

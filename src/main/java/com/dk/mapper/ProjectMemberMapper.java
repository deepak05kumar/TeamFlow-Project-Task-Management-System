package com.dk.mapper;

import org.springframework.stereotype.Component;

import com.dk.dto.ProjectMemberResponse;
import com.dk.entity.ProjectMember;

@Component
public class ProjectMemberMapper {

	public ProjectMemberResponse toResponse(ProjectMember member) {

		if (member == null) {
			return null;
		}

		return ProjectMemberResponse.builder().id(member.getId()).userId(member.getUser().getId())
				.name(member.getUser().getName()).email(member.getUser().getEmail())
				.projectRole(member.getProjectRole()).joinedAt(member.getJoinedAt()).build();
	}
}
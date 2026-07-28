package com.dk.mapper;

import org.springframework.stereotype.Component;

import com.dk.dto.UserResponse;
import com.dk.entity.User;

@Component
public class UserMapper {

	public UserResponse toResponse(User user) {

		if (user == null) {
			return null;
		}

		return UserResponse.builder().id(user.getId()).name(user.getName()).email(user.getEmail()).role(user.getRole())
				.createdAt(user.getCreatedAt()).build();
	}
}
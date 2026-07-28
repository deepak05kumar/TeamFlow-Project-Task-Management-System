package com.dk.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.dk.entity.User;
import com.dk.exception.ResourceNotFoundException;
import com.dk.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class CurrentUserService {

	private final UserRepository userRepository;

	public User getCurrentUser() {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		if (authentication == null || !authentication.isAuthenticated()) {

			throw new IllegalStateException("No authenticated user found");
		}

		String email = authentication.getName();

		log.debug("Resolving current authenticated user: email={}", email);

		User user = userRepository.findByEmail(email)
				.orElseThrow(() -> new ResourceNotFoundException("Authenticated user not found"));

		log.debug("Current authenticated user resolved: userId={}, email={}", user.getId(), user.getEmail());

		return user;
	}
}
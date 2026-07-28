package com.dk.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dk.dto.RegisterRequest;
import com.dk.dto.UserResponse;
import com.dk.entity.Role;
import com.dk.entity.User;
import com.dk.exception.DuplicateResourceException;
import com.dk.mapper.UserMapper;
import com.dk.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final UserMapper userMapper;

	@Transactional
	public UserResponse register(RegisterRequest request) {

		log.info("User registration attempt: email={}", request.getEmail());

		if (userRepository.existsByEmail(request.getEmail())) {

			log.warn("User registration rejected - email already exists: email={}", request.getEmail());

			throw new DuplicateResourceException("Email already registered");
		}

		User user = User.builder().name(request.getName()).email(request.getEmail())
				.password(passwordEncoder.encode(request.getPassword())).role(Role.USER).build();

		User savedUser = userRepository.save(user);

		log.info("User registered successfully: userId={}, email={}, role={}", savedUser.getId(), savedUser.getEmail(),
				savedUser.getRole());

		return userMapper.toResponse(savedUser);
	}
}
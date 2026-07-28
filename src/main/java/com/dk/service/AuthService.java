package com.dk.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.dk.dto.LoginRequest;
import com.dk.dto.LoginResponse;
import com.dk.entity.User;
import com.dk.exception.ResourceNotFoundException;
import com.dk.repository.UserRepository;
import com.dk.security.JwtService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

	private final AuthenticationManager authenticationManager;
	private final UserRepository userRepository;
	private final JwtService jwtService;

	public LoginResponse login(LoginRequest request) {

		log.info("Login attempt: email={}", request.getEmail());

		try {

			Authentication authentication = authenticationManager
					.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

			UserDetails userDetails = (UserDetails) authentication.getPrincipal();

			String token = jwtService.generateToken(userDetails);

			User user = userRepository.findByEmail(request.getEmail())
					.orElseThrow(() -> new ResourceNotFoundException("User not found"));

			log.info("User login successful: userId={}, email={}, role={}", user.getId(), user.getEmail(),
					user.getRole());

			return LoginResponse.builder().id(user.getId()).name(user.getName()).email(user.getEmail())
					.role(user.getRole()).token(token).build();

		} catch (AuthenticationException ex) {

			log.warn("User login failed: email={}", request.getEmail());

			throw ex;
		}
	}
}

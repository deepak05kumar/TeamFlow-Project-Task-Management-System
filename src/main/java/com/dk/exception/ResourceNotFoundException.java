package com.dk.exception;

public class ResourceNotFoundException extends RuntimeException {

	private static final long serialVersionUID = -4855771206838836323L;

	public ResourceNotFoundException(String message) {
		super(message);
	}
}
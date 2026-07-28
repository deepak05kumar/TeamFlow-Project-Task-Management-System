package com.dk.exception;

public class InvalidTaskStatusException extends RuntimeException {

	private static final long serialVersionUID = 6881065998577283847L;

	public InvalidTaskStatusException(String message) {
        super(message);
    }
}
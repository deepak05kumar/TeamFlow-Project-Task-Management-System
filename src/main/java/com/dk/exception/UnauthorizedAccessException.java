package com.dk.exception;

public class UnauthorizedAccessException extends RuntimeException {

    	private static final long serialVersionUID = 382133306186558834L;

	public UnauthorizedAccessException(String message) {
        super(message);
    }
}
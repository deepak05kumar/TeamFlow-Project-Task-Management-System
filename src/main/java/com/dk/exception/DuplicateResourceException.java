package com.dk.exception;

public class DuplicateResourceException extends RuntimeException {

	private static final long serialVersionUID = 4687607529919056160L;

	public DuplicateResourceException(String message) {
		super(message);
	}
}
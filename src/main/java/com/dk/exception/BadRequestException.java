package com.dk.exception;

public class BadRequestException extends RuntimeException {

	private static final long serialVersionUID = 7813512430572775169L;

	public BadRequestException(String message) {
		super(message);
	}
}
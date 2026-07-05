package com.demo.spring_erasm.exception;

public class InvalidRequestStatusException extends RuntimeException {

	public InvalidRequestStatusException(String message) {
		super(message);
	}

}
package com.demo.spring_erasm.exception;

public class EmployeeSkillAlreadyExistsException extends RuntimeException {

    public EmployeeSkillAlreadyExistsException(String message) {
        super(message);
    }
    
}

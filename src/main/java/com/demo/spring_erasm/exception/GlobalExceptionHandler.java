package com.demo.spring_erasm.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.demo.spring_erasm.utils.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

	@ExceptionHandler(UserAlreadyExistsException.class)
	public ResponseEntity<ApiResponse<Object>> handleUserAlreadyExists(UserAlreadyExistsException ex) {

		ApiResponse<Object> response = new ApiResponse<>(false, ex.getMessage(), null);

		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}

	@ExceptionHandler(EmployeeAlreadyExistsException.class)
	public ResponseEntity<ApiResponse<Object>> handleEmployeeAlreadyExists(EmployeeAlreadyExistsException ex) {

		ApiResponse<Object> response = new ApiResponse<>(false, ex.getMessage(), null);

		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}

	@ExceptionHandler(RoleNotFoundException.class)
	public ResponseEntity<ApiResponse<Object>> handleRoleNotFound(RoleNotFoundException ex) {

		ApiResponse<Object> response = new ApiResponse<>(false, ex.getMessage(), null);

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ApiResponse<Object>> handleHttpMessageNotReadable(HttpMessageNotReadableException ex) {

		String message = ex.getMostSpecificCause().getMessage();

		if (message.contains("RoleName")) {
			message = "Invalid role. Allowed values are: ADMIN, DELIVERY_MANAGER, RESOURCE_MANAGER, EMPLOYEE, AUDITOR.";
		} else {
			message = "Invalid JSON request body.";
		}

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(false, message, null));
	}

	@ExceptionHandler(BadCredentialsException.class)
	public ResponseEntity<ApiResponse<Object>> handleBadRequest(BadCredentialsException ex) {
		log.warn("Unauthorized access attempt. Bad credentials provided.");
		ApiResponse<Object> response = new ApiResponse<>(false, "Invalid email or password, please try again.", null);

		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
	}

	@ExceptionHandler(UsernameNotFoundException.class)
	public ResponseEntity<ApiResponse<Object>> handleUsernameNotFoundException(UsernameNotFoundException ex) {
		log.warn("Unauthorized access attempt. Username not found.");
		ApiResponse<Object> response = new ApiResponse<>(false, "Invalid email or password.", null);

		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
	}

	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<ApiResponse<Object>> handleUserNotFoundException(UserNotFoundException ex) {

		ApiResponse<Object> response = new ApiResponse<>(false, ex.getMessage(), null);

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiResponse<Map<String, String>>> handleValidationException(
			MethodArgumentNotValidException ex) {

		log.warn("Invalid request payload received. Validation failed.");

		Map<String, String> errors = new HashMap<>();

		for (FieldError error : ex.getBindingResult().getFieldErrors()) {
			errors.put(error.getField(), error.getDefaultMessage());
		}

		ApiResponse<Map<String, String>> response = new ApiResponse<>(false, "Validation failed", errors);

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<ApiResponse<Object>> handleEmployeeNotFoundException(EmployeeNotFoundException ex) {

		ApiResponse<Object> response = new ApiResponse<>(false, ex.getMessage(), null);

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<ApiResponse<Object>> handleAccessDeniedException(AccessDeniedException ex) {
		
		log.warn("Unauthorized access attempt. Access denied.");

		ApiResponse<Object> response = new ApiResponse<>(false, "You do not have permission to access this resource.",
				null);

		return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
	}

	@ExceptionHandler(SkillAlreadyExistsException.class)
	public ResponseEntity<ApiResponse<Object>> handleSkillAlreadyExistsException(SkillAlreadyExistsException ex) {

		ApiResponse<Object> response = new ApiResponse<>(false, ex.getMessage(), null);

		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}

	@ExceptionHandler(SkillNotFoundException.class)
	public ResponseEntity<ApiResponse<Object>> handleSkillNotFoundException(SkillNotFoundException ex) {

		ApiResponse<Object> response = new ApiResponse<>(false, ex.getMessage(), null);

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	@ExceptionHandler(EmployeeSkillAlreadyExistsException.class)
	public ResponseEntity<ApiResponse<Object>> handleEmployeeSkillAlreadyExistsException(
			EmployeeSkillAlreadyExistsException ex) {

		ApiResponse<Object> response = new ApiResponse<>(false, ex.getMessage(), null);

		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}

	@ExceptionHandler(EmployeeSkillNotFoundException.class)
	public ResponseEntity<ApiResponse<Object>> handleEmployeeSkillNotFoundException(EmployeeSkillNotFoundException ex) {

		ApiResponse<Object> response = new ApiResponse<>(false, ex.getMessage(), null);

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	@ExceptionHandler(CertificationNotFoundException.class)
	public ResponseEntity<ApiResponse<Object>> handleCertificationNotFoundException(CertificationNotFoundException ex) {

		ApiResponse<Object> response = new ApiResponse<>(false, ex.getMessage(), null);

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	@ExceptionHandler(ProjectAlreadyExistsException.class)
	public ResponseEntity<ApiResponse<Object>> handleProjectAlreadyExistsException(ProjectAlreadyExistsException ex) {

		ApiResponse<Object> response = new ApiResponse<>(false, ex.getMessage(), null);

		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}

	@ExceptionHandler(ProjectNotFoundException.class)
	public ResponseEntity<ApiResponse<Object>> handleProjectNotFoundException(ProjectNotFoundException ex) {

		ApiResponse<Object> response = new ApiResponse<>(false, ex.getMessage(), null);

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	@ExceptionHandler(InvalidRequestStatusException.class)
	public ResponseEntity<ApiResponse<Object>> handleInvalidRequestStatusException(
			InvalidRequestStatusException ex) {

		log.warn("Invalid request status transition attempt: {}", ex.getMessage());

		ApiResponse<Object> response = new ApiResponse<>(false, ex.getMessage(), null);

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	@ExceptionHandler(ResourceRequestNotFoundException.class)
	public ResponseEntity<ApiResponse<Object>> handleResourceRequestNotFoundException(
			ResourceRequestNotFoundException ex) {

		ApiResponse<Object> response = new ApiResponse<>(false, ex.getMessage(), null);

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	@ExceptionHandler(ResourceRequestDetailNotFoundException.class)
	public ResponseEntity<ApiResponse<Object>> handleResourceRequestDetailNotFoundException(
			ResourceRequestDetailNotFoundException ex) {

		ApiResponse<Object> response = new ApiResponse<>(false, ex.getMessage(), null);

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	@ExceptionHandler(AllocationException.class)
	public ResponseEntity<ApiResponse<Object>> handleAllocationException(AllocationException ex) {

		ApiResponse<Object> response = new ApiResponse<>(false, ex.getMessage(), null);

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	@ExceptionHandler(org.springframework.dao.DataAccessException.class)
	public ResponseEntity<ApiResponse<Object>> handleDatabaseException(org.springframework.dao.DataAccessException ex) {
		log.error("Database failure occurred: {}", ex.getMessage(), ex);
		ApiResponse<Object> response = new ApiResponse<>(false, "A database error occurred. Please try again later.", null);

		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse<Object>> handleGenericException(Exception ex) {
		log.error("System exception occurred", ex);
		ApiResponse<Object> response = new ApiResponse<>(false, "Something went wrong. please try again later", null);

		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	}
}

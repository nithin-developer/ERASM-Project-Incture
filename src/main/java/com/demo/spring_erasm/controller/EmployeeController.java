package com.demo.spring_erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.spring_erasm.dto.common.PageResponse;
import com.demo.spring_erasm.dto.employee.EmployeeRequest;
import com.demo.spring_erasm.dto.employee.EmployeeResponse;
import com.demo.spring_erasm.service.EmployeeService;
import com.demo.spring_erasm.utils.ApiResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;

	@GetMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<ApiResponse<List<EmployeeResponse>>> getAllEmployees() {

		List<EmployeeResponse> employees = employeeService.getAllEmployees();

		return ResponseEntity.ok(new ApiResponse<>(true, "Employees fetched successfully.", employees));
	}

	@GetMapping("/page")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<ApiResponse<PageResponse<EmployeeResponse>>> getEmployees(
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size,
			@RequestParam(defaultValue = "employeeName") String sortBy,
			@RequestParam(defaultValue = "asc") String direction,
			@RequestParam(required = false) String keyword) {

		return ResponseEntity.ok(new ApiResponse<>(true, "Employees fetched successfully.",
				employeeService.getEmployees(page, size, sortBy, direction, keyword)));
	}

	@GetMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<ApiResponse<EmployeeResponse>> getEmployeeById(@PathVariable Long id) {

		EmployeeResponse employee = employeeService.getEmployeeById(id);

		return ResponseEntity.ok(new ApiResponse<>(true, "Employee fetched successfully.", employee));
	}

	@GetMapping("/profile")
	public ResponseEntity<ApiResponse<EmployeeResponse>> getProfile(Authentication authentication) {

		EmployeeResponse employee = employeeService.getProfile(authentication);

		return ResponseEntity.ok(new ApiResponse<>(true, "Profile fetched successfully.", employee));
	}

	@PutMapping("/profile")
	public ResponseEntity<ApiResponse<EmployeeResponse>> updateProfile(Authentication authentication,
			@Valid @RequestBody EmployeeRequest request) {

		EmployeeResponse employee = employeeService.updateProfile(authentication, request);

		return ResponseEntity.ok(new ApiResponse<>(true, "Profile updated successfully.", employee));
	}

	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<ApiResponse<Object>> deleteEmployee(@PathVariable Long id) {

		employeeService.deleteEmployee(id);

		return ResponseEntity.status(HttpStatus.OK)
				.body(new ApiResponse<>(true, "Employee deleted successfully.", null));
	}

}

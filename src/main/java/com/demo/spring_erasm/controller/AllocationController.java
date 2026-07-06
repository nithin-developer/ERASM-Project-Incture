package com.demo.spring_erasm.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.spring_erasm.dto.common.PageResponse;
import com.demo.spring_erasm.dto.allocation.AllocationRequest;
import com.demo.spring_erasm.dto.allocation.AllocationResponse;
import com.demo.spring_erasm.dto.allocation.EmployeeUtilizationResponse;
import com.demo.spring_erasm.service.AllocationService;
import com.demo.spring_erasm.utils.ApiResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/allocations")
public class AllocationController {

	private final AllocationService allocationService;

	public AllocationController(AllocationService allocationService) {
		this.allocationService = allocationService;
	}

	@PostMapping
	@PreAuthorize("hasRole('RESOURCE_MANAGER')")
	public ResponseEntity<ApiResponse<AllocationResponse>> allocateEmployee(
			@Valid @RequestBody AllocationRequest request) {

		AllocationResponse response = allocationService.allocateEmployee(request);
		ApiResponse<AllocationResponse> apiResponse = new ApiResponse<>(true, "Employee allocated successfully.",
				response);
		return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
	}

	@GetMapping
	@PreAuthorize("hasAnyRole('ADMIN','RESOURCE_MANAGER','DELIVERY_MANAGER')")
	public ResponseEntity<ApiResponse<List<AllocationResponse>>> getAllAllocations() {

		List<AllocationResponse> response = allocationService.getAllAllocations();
		ApiResponse<List<AllocationResponse>> apiResponse = new ApiResponse<>(true, "Allocations fetched successfully.",
				response);

		return ResponseEntity.ok(apiResponse);
	}

	@GetMapping("/page")
	@PreAuthorize("hasAnyRole('ADMIN','RESOURCE_MANAGER','DELIVERY_MANAGER')")
	public ResponseEntity<ApiResponse<PageResponse<AllocationResponse>>> getAllocations(
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size,
			@RequestParam(defaultValue = "allocationId") String sortBy,
			@RequestParam(defaultValue = "asc") String direction,
			@RequestParam(required = false) String keyword) {

		return ResponseEntity.ok(new ApiResponse<>(true, "Allocations fetched successfully.",
				allocationService.getAllocations(page, size, sortBy, direction, keyword)));
	}

	@GetMapping("/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','RESOURCE_MANAGER','DELIVERY_MANAGER')")
	public ResponseEntity<ApiResponse<AllocationResponse>> getAllocationById(@PathVariable Long id) {

		AllocationResponse response = allocationService.getAllocationById(id);
		ApiResponse<AllocationResponse> apiResponse = new ApiResponse<>(true, "Allocation fetched successfully.",
				response);

		return ResponseEntity.ok(apiResponse);
	}

	@PutMapping("/{id}")
	@PreAuthorize("hasRole('RESOURCE_MANAGER')")
	public ResponseEntity<ApiResponse<AllocationResponse>> reallocateEmployee(@PathVariable Long id,
			@Valid @RequestBody AllocationRequest request) {

		AllocationResponse response = allocationService.reallocateEmployee(id, request);
		ApiResponse<AllocationResponse> apiResponse = new ApiResponse<>(true, "Employee reallocated successfully.",
				response);

		return ResponseEntity.ok(apiResponse);
	}

	@PostMapping("/{id}/release")
	@PreAuthorize("hasRole('RESOURCE_MANAGER')")
	public ResponseEntity<ApiResponse<AllocationResponse>> releaseEmployee(@PathVariable Long id) {

		AllocationResponse response = allocationService.releaseEmployee(id);
		ApiResponse<AllocationResponse> apiResponse = new ApiResponse<>(true, "Employee released successfully.",
				response);

		return ResponseEntity.ok(apiResponse);
	}

	@GetMapping("/utilization/{employeeId}")
	@PreAuthorize("hasAnyRole('ADMIN','RESOURCE_MANAGER','DELIVERY_MANAGER')")
	public ResponseEntity<ApiResponse<EmployeeUtilizationResponse>> getEmployeeUtilization(
			@PathVariable Long employeeId) {

		EmployeeUtilizationResponse response = allocationService.getEmployeeUtilization(employeeId);
		ApiResponse<EmployeeUtilizationResponse> apiResponse = new ApiResponse<>(true,
				"Employee utilization fetched successfully.", response);

		return ResponseEntity.ok(apiResponse);
	}

}

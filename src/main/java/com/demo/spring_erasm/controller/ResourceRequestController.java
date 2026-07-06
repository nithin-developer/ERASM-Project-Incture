package com.demo.spring_erasm.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

import com.demo.spring_erasm.dto.common.PageResponse;
import com.demo.spring_erasm.dto.resource_request.ResourceRequestRequest;
import com.demo.spring_erasm.dto.resource_request.ResourceRequestResponse;
import com.demo.spring_erasm.utils.ApiResponse;
import com.demo.spring_erasm.service.ResourceRequestService;

@RestController
@RequestMapping("/api/resource-requests")
public class ResourceRequestController {

	private final ResourceRequestService resourceRequestService;

	public ResourceRequestController(ResourceRequestService resourceRequestService) {
		this.resourceRequestService = resourceRequestService;
	}

	@PostMapping
	@PreAuthorize("hasRole('DELIVERY_MANAGER')")
	public ResponseEntity<ApiResponse<ResourceRequestResponse>> createRequest(
			@Valid @RequestBody ResourceRequestRequest request) {

		ResourceRequestResponse response = resourceRequestService.createRequest(request);
		ApiResponse<ResourceRequestResponse> apiResponse = new ApiResponse<>(true,
				"Resource request created successfully.", response);

		return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
	}

	@GetMapping
	@PreAuthorize("hasAnyRole('ADMIN','DELIVERY_MANAGER','RESOURCE_MANAGER')")
	public ResponseEntity<ApiResponse<List<ResourceRequestResponse>>> getAllRequests() {

		List<ResourceRequestResponse> response = resourceRequestService.getAllRequests();
		ApiResponse<List<ResourceRequestResponse>> apiResponse = new ApiResponse<>(true,
				"Resource requests fetched successfully.", response);

		return ResponseEntity.ok(apiResponse);
	}

	@GetMapping("/page")
	@PreAuthorize("hasAnyRole('ADMIN','DELIVERY_MANAGER','RESOURCE_MANAGER')")
	public ResponseEntity<ApiResponse<PageResponse<ResourceRequestResponse>>> getRequests(
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size,
			@RequestParam(defaultValue = "requestId") String sortBy,
			@RequestParam(defaultValue = "asc") String direction,
			@RequestParam(required = false) String keyword) {

		return ResponseEntity.ok(new ApiResponse<>(true, "Resource requests fetched successfully.",
				resourceRequestService.getResourceRequests(page, size, sortBy, direction, keyword)));
	}

	@GetMapping("/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','DELIVERY_MANAGER','RESOURCE_MANAGER')")
	public ResponseEntity<ApiResponse<ResourceRequestResponse>> getRequestById(@PathVariable Long id) {

		ResourceRequestResponse response = resourceRequestService.getRequestById(id);
		ApiResponse<ResourceRequestResponse> apiResponse = new ApiResponse<>(true,
				"Resource request fetched successfully.", response);

		return ResponseEntity.ok(apiResponse);
	}

	@PutMapping("/{id}")
	@PreAuthorize("hasRole('DELIVERY_MANAGER')")
	public ResponseEntity<ApiResponse<ResourceRequestResponse>> updateRequest(@PathVariable Long id,
			@Valid @RequestBody ResourceRequestRequest request) {

		ResourceRequestResponse response = resourceRequestService.updateRequest(id, request);
		ApiResponse<ResourceRequestResponse> apiResponse = new ApiResponse<>(true,
				"Resource request updated successfully.", response);

		return ResponseEntity.ok(apiResponse);
	}

	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('DELIVERY_MANAGER')")
	public ResponseEntity<ApiResponse<Object>> deleteRequest(@PathVariable Long id) {

		resourceRequestService.deleteRequest(id);
		ApiResponse<Object> apiResponse = new ApiResponse<>(true, "Resource request deleted successfully.", null);

		return ResponseEntity.ok(apiResponse);
	}

	@PostMapping("/{id}/submit")
	@PreAuthorize("hasRole('DELIVERY_MANAGER')")
	public ResponseEntity<ApiResponse<ResourceRequestResponse>> submitRequest(@PathVariable Long id) {

		ResourceRequestResponse response = resourceRequestService.submitRequest(id);
		ApiResponse<ResourceRequestResponse> apiResponse = new ApiResponse<>(true,
				"Resource request submitted successfully.", response);

		return ResponseEntity.ok(apiResponse);
	}

	@PostMapping("/{id}/approve")
	@PreAuthorize("hasRole('RESOURCE_MANAGER')")
	public ResponseEntity<ApiResponse<ResourceRequestResponse>> approveRequest(@PathVariable Long id) {

		ResourceRequestResponse response = resourceRequestService.approveRequest(id);
		ApiResponse<ResourceRequestResponse> apiResponse = new ApiResponse<>(true,
				"Resource request approved successfully.", response);

		return ResponseEntity.ok(apiResponse);
	}

	@PostMapping("/{id}/reject")
	@PreAuthorize("hasRole('RESOURCE_MANAGER')")
	public ResponseEntity<ApiResponse<ResourceRequestResponse>> rejectRequest(@PathVariable Long id) {

		ResourceRequestResponse response = resourceRequestService.rejectRequest(id);
		ApiResponse<ResourceRequestResponse> apiResponse = new ApiResponse<>(true,
				"Resource request rejected successfully.", response);

		return ResponseEntity.ok(apiResponse);
	}

	@PostMapping("/{id}/allocate")
	@PreAuthorize("hasRole('RESOURCE_MANAGER')")
	public ResponseEntity<ApiResponse<ResourceRequestResponse>> allocateRequest(@PathVariable Long id) {

		ResourceRequestResponse response = resourceRequestService.allocateRequest(id);
		ApiResponse<ResourceRequestResponse> apiResponse = new ApiResponse<>(true,
				"Resource request allocated successfully.", response);

		return ResponseEntity.ok(apiResponse);
	}

	@PostMapping("/{id}/complete")
	@PreAuthorize("hasRole('RESOURCE_MANAGER')")
	public ResponseEntity<ApiResponse<ResourceRequestResponse>> completeRequest(@PathVariable Long id) {

		ResourceRequestResponse response = resourceRequestService.completeRequest(id);
		ApiResponse<ResourceRequestResponse> apiResponse = new ApiResponse<>(true,
				"Resource request completed successfully.", response);

		return ResponseEntity.ok(apiResponse);
	}
}

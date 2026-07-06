package com.demo.spring_erasm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.spring_erasm.dto.dashboard.DashboardResponse;
import com.demo.spring_erasm.service.DashboardService;
import com.demo.spring_erasm.utils.ApiResponse;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

	@Autowired
	private DashboardService dashboardService;

	@GetMapping
	@PreAuthorize("hasAnyRole('ADMIN','RESOURCE_MANAGER','DELIVERY_MANAGER')")
	public ResponseEntity<ApiResponse<DashboardResponse>> getDashboard() {

		DashboardResponse response = dashboardService.getDashboard();
		ApiResponse<DashboardResponse> apiResponse = new ApiResponse<>(true, "Dashboard fetched successfully.",
				response);

		return ResponseEntity.ok(apiResponse);

	}

}
package com.demo.spring_erasm.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.spring_erasm.dto.report.BenchEmployeeReportResponse;
import com.demo.spring_erasm.dto.report.EmployeeUtilizationReportResponse;
import com.demo.spring_erasm.dto.report.ProjectAllocationReportResponse;
import com.demo.spring_erasm.dto.report.ResourceRequestReportResponse;
import com.demo.spring_erasm.dto.report.SkillInventoryReportResponse;
import com.demo.spring_erasm.service.ReportService;
import com.demo.spring_erasm.utils.ApiResponse;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/employee-utilization")
    @PreAuthorize("hasAnyRole('ADMIN','RESOURCE_MANAGER')")
    public ResponseEntity<ApiResponse<List<EmployeeUtilizationReportResponse>>> employeeUtilization() {

        ApiResponse<List<EmployeeUtilizationReportResponse>> apiResponse = new ApiResponse<>(true,
                "Employee utilization report fetched successfully.", reportService.getEmployeeUtilizationReport());

        return ResponseEntity.ok(apiResponse);

    }

    @GetMapping("/bench")
    @PreAuthorize("hasAnyRole('ADMIN','RESOURCE_MANAGER')")
    public ResponseEntity<ApiResponse<List<BenchEmployeeReportResponse>>> benchEmployees() {

        ApiResponse<List<BenchEmployeeReportResponse>> apiResponse = new ApiResponse<>(true,
                "Bench employee report fetched successfully.", reportService.getBenchEmployees());

        return ResponseEntity.ok(apiResponse);

    }

    @GetMapping("/project-allocation")
    @PreAuthorize("hasAnyRole('ADMIN','RESOURCE_MANAGER','DELIVERY_MANAGER')")
    public ResponseEntity<ApiResponse<List<ProjectAllocationReportResponse>>> projectAllocation() {

        ApiResponse<List<ProjectAllocationReportResponse>> apiResponse = new ApiResponse<>(true,
                "Project allocation report fetched successfully.", reportService.getProjectAllocationReport());

        return ResponseEntity.ok(apiResponse);

    }

    @GetMapping("/resource-requests")
    @PreAuthorize("hasAnyRole('ADMIN','RESOURCE_MANAGER','DELIVERY_MANAGER')")
    public ResponseEntity<ApiResponse<List<ResourceRequestReportResponse>>> resourceRequests() {

        ApiResponse<List<ResourceRequestReportResponse>> apiResponse = new ApiResponse<>(true,
                "Resource request report fetched successfully.", reportService.getResourceRequestReport());

        return ResponseEntity.ok(apiResponse);

    }

    @GetMapping("/skills")
    @PreAuthorize("hasAnyRole('ADMIN','RESOURCE_MANAGER')")
    public ResponseEntity<ApiResponse<List<SkillInventoryReportResponse>>> skills() {

        ApiResponse<List<SkillInventoryReportResponse>> apiResponse = new ApiResponse<>(true,
                "Skill inventory report fetched successfully.", reportService.getSkillInventoryReport());

        return ResponseEntity.ok(apiResponse);

    }

}
package com.demo.spring_erasm.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.demo.spring_erasm.dto.report.BenchEmployeeReportResponse;
import com.demo.spring_erasm.dto.report.EmployeeUtilizationReportResponse;
import com.demo.spring_erasm.dto.report.ProjectAllocationReportResponse;
import com.demo.spring_erasm.dto.report.ResourceRequestReportResponse;
import com.demo.spring_erasm.dto.report.SkillInventoryReportResponse;
import com.demo.spring_erasm.entity.Allocation;
import com.demo.spring_erasm.entity.Employee;
import com.demo.spring_erasm.entity.Project;
import com.demo.spring_erasm.entity.ResourceRequest;
import com.demo.spring_erasm.enums.AllocationStatus;
import com.demo.spring_erasm.repository.AllocationRepository;
import com.demo.spring_erasm.repository.EmployeeRepository;
import com.demo.spring_erasm.repository.ProjectRepository;
import com.demo.spring_erasm.repository.ResourceRequestRepository;
import com.demo.spring_erasm.repository.SkillRepository;

@Service
public class ReportService {

    private final EmployeeRepository employeeRepository;
    private final AllocationRepository allocationRepository;
    private final ProjectRepository projectRepository;
    private final ResourceRequestRepository requestRepository;
    private final SkillRepository skillRepository;

    public ReportService(EmployeeRepository employeeRepository, AllocationRepository allocationRepository,
            ProjectRepository projectRepository, ResourceRequestRepository requestRepository,
            SkillRepository skillRepository) {

        this.employeeRepository = employeeRepository;
        this.allocationRepository = allocationRepository;
        this.projectRepository = projectRepository;
        this.requestRepository = requestRepository;
        this.skillRepository = skillRepository;
    }

    public List<EmployeeUtilizationReportResponse> getEmployeeUtilizationReport() {

        return employeeRepository.findAll()
                .stream()
                .map(this::mapToEmployeeUtilization)
                .toList();

    }

    public List<BenchEmployeeReportResponse> getBenchEmployees() {

        return employeeRepository.findAll()
                .stream()
                .filter(employee -> allocationRepository.findByEmployee(employee)
                        .stream()
                        .noneMatch(allocation -> allocation.getStatus() == AllocationStatus.ACTIVE))
                .map(this::mapToBenchEmployee)
                .toList();

    }

    public List<ProjectAllocationReportResponse> getProjectAllocationReport() {

        return projectRepository.findAll()
                .stream()
                .map(this::mapToProjectAllocation)
                .toList();

    }

    public List<ResourceRequestReportResponse> getResourceRequestReport() {

        return requestRepository.findAll()
                .stream()
                .map(this::mapToResourceRequest)
                .toList();

    }

    public List<SkillInventoryReportResponse> getSkillInventoryReport() {

        return skillRepository.findSkillInventoryReport();

    }

    private EmployeeUtilizationReportResponse mapToEmployeeUtilization(Employee employee) {

        int allocatedPercentage = allocationRepository.findByEmployee(employee)
                .stream()
                .filter(allocation -> allocation.getStatus() == AllocationStatus.ACTIVE)
                .mapToInt(Allocation::getAllocationPercentage)
                .sum();
        int benchPercentage = Math.max(0, 100 - allocatedPercentage);

        return new EmployeeUtilizationReportResponse(employee.getEmployeeId(), employee.getEmployeeCode(),
                employee.getEmployeeName(), allocatedPercentage, benchPercentage);

    }

    private BenchEmployeeReportResponse mapToBenchEmployee(Employee employee) {

        return new BenchEmployeeReportResponse(employee.getEmployeeId(), employee.getEmployeeCode(),
                employee.getEmployeeName(), employee.getDepartment(), employee.getDesignation());

    }

    private ProjectAllocationReportResponse mapToProjectAllocation(Project project) {

        List<Allocation> allocations = allocationRepository.findByProject(project)
                .stream()
                .filter(allocation -> allocation.getStatus() == AllocationStatus.ACTIVE)
                .toList();

        long totalAllocatedEmployees = allocations.stream()
                .map(Allocation::getEmployee)
                .map(Employee::getEmployeeId)
                .distinct()
                .count();
        int totalAllocationPercentage = allocations.stream()
                .mapToInt(Allocation::getAllocationPercentage)
                .sum();

        return new ProjectAllocationReportResponse(project.getProjectId(), project.getName(), project.getClientName(),
                totalAllocatedEmployees, totalAllocationPercentage);

    }

    private ResourceRequestReportResponse mapToResourceRequest(ResourceRequest request) {

        LocalDate requestDate = request.getCreatedAt() != null ? request.getCreatedAt().toLocalDate() : null;

        return new ResourceRequestReportResponse(request.getRequestId(), request.getProject().getName(),
                request.getRequestedBy().getEmployeeName(), request.getStatus(), requestDate);

    }

}
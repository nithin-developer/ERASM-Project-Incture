package com.demo.spring_erasm.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.demo.spring_erasm.dto.common.PageResponse;
import com.demo.spring_erasm.dto.allocation.AllocationRequest;
import com.demo.spring_erasm.dto.allocation.AllocationResponse;
import com.demo.spring_erasm.dto.allocation.EmployeeUtilizationResponse;
import com.demo.spring_erasm.entity.Allocation;
import com.demo.spring_erasm.entity.Employee;
import com.demo.spring_erasm.entity.ResourceRequest;
import com.demo.spring_erasm.entity.ResourceRequestDetail;
import com.demo.spring_erasm.enums.AllocationStatus;
import com.demo.spring_erasm.enums.RequestStatus;
import com.demo.spring_erasm.exception.AllocationException;
import com.demo.spring_erasm.exception.EmployeeNotFoundException;
import com.demo.spring_erasm.exception.ResourceRequestDetailNotFoundException;
import com.demo.spring_erasm.repository.AllocationRepository;
import com.demo.spring_erasm.repository.EmployeeRepository;
import com.demo.spring_erasm.repository.ResourceRequestDetailRepository;
import com.demo.spring_erasm.repository.ResourceRequestRepository;

@Service
public class AllocationService {

	private static final Logger log = LoggerFactory.getLogger(AllocationService.class);

	private final AllocationRepository allocationRepository;
	private final EmployeeRepository employeeRepository;
	private final ResourceRequestDetailRepository requestDetailRepository;
	private final ResourceRequestRepository requestRepository;

	public AllocationService(AllocationRepository allocationRepository, EmployeeRepository employeeRepository,
			ResourceRequestDetailRepository requestDetailRepository, ResourceRequestRepository requestRepository) {

		this.allocationRepository = allocationRepository;
		this.employeeRepository = employeeRepository;
		this.requestDetailRepository = requestDetailRepository;
		this.requestRepository = requestRepository;
	}

	public static AllocationResponse mapToResponse(Allocation allocation) {

		AllocationResponse response = new AllocationResponse();
		response.setAllocationId(allocation.getAllocationId());
		response.setEmployeeName(allocation.getEmployee().getEmployeeName());
		response.setEmployeeCode(allocation.getEmployee().getEmployeeCode());
		response.setProjectName(allocation.getProject().getName());
		response.setSkillName(allocation.getResourceRequestDetail().getSkill().getName());
		response.setAllocationPercentage(allocation.getAllocationPercentage());
		response.setBillable(allocation.getBillable());
		response.setStartDate(allocation.getStartDate());
		response.setEndDate(allocation.getEndDate());
		response.setStatus(allocation.getStatus());

		return response;

	}

	public AllocationResponse allocateEmployee(AllocationRequest request) {

		Employee employee = employeeRepository.findById(request.getEmployeeId())
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found."));

		ResourceRequestDetail requestDetail = requestDetailRepository.findById(request.getRequestDetailId())
				.orElseThrow(() -> new ResourceRequestDetailNotFoundException("Resource request detail not found."));

		if (requestDetail.getAllocatedCount() >= requestDetail.getRequiredCount()) {
			throw new AllocationException("All required resources have already been allocated for this skill.");
		}

		int currentAllocation = calculateCurrentAllocation(employee);

		if (currentAllocation + request.getAllocationPercentage() > 100) {

			throw new AllocationException("Employee allocation cannot exceed 100%.");

		}

		Allocation allocation = new Allocation();

		allocation.setEmployee(employee);
		allocation.setProject(requestDetail.getResourceRequest().getProject());
		allocation.setResourceRequestDetail(requestDetail);
		allocation.setAllocationPercentage(request.getAllocationPercentage());
		allocation.setBillable(request.getBillable());
		allocation.setStartDate(request.getStartDate());
		allocation.setEndDate(request.getEndDate());
		allocation.setStatus(AllocationStatus.ACTIVE);

		allocationRepository.save(allocation);

		requestDetail.setAllocatedCount(requestDetail.getAllocatedCount() + 1);

		updateRequestStatus(requestDetail.getResourceRequest());

		log.info("Resource allocated successfully: Employee {} to Project {} ({}%)", employee.getEmployeeName(), requestDetail.getResourceRequest().getProject().getName(), request.getAllocationPercentage());

		return mapToResponse(allocation);

	}

	private int calculateCurrentAllocation(Employee employee) {

		return allocationRepository.findByEmployee(employee).stream()
				.filter(allocation -> allocation.getStatus() == AllocationStatus.ACTIVE)
				.mapToInt(Allocation::getAllocationPercentage).sum();

	}

	private void updateRequestStatus(ResourceRequest request) {

		boolean completed = request.getRequestDetails().stream()
				.allMatch(detail -> detail.getAllocatedCount() >= detail.getRequiredCount());

		if (completed) {

			request.setStatus(RequestStatus.ALLOCATED);

			requestRepository.save(request);

		}

	}

	public List<AllocationResponse> getAllAllocations() {

		return allocationRepository.findAll().stream().map(AllocationService::mapToResponse).toList();

	}

	public PageResponse<AllocationResponse> getAllocations(int page, int size, String sortBy, String direction,
			String keyword) {

		Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		Pageable pageable = PageRequest.of(page, size, sort);
		Page<Allocation> allocationPage;

		if (keyword == null || keyword.isBlank()) {
			allocationPage = allocationRepository.findAll(pageable);
		} else {
			allocationPage = allocationRepository.searchAllocations(keyword, pageable);
		}

		List<AllocationResponse> allocations = allocationPage.getContent().stream().map(AllocationService::mapToResponse)
				.toList();

		PageResponse<AllocationResponse> response = new PageResponse<>();
		response.setContent(allocations);
		response.setPage(allocationPage.getNumber());
		response.setSize(allocationPage.getSize());
		response.setTotalElements(allocationPage.getTotalElements());
		response.setTotalPages(allocationPage.getTotalPages());
		response.setFirst(allocationPage.isFirst());
		response.setLast(allocationPage.isLast());

		return response;

	}

	public AllocationResponse getAllocationById(Long id) {

		Allocation allocation = allocationRepository.findById(id)
				.orElseThrow(() -> new AllocationException("Allocation not found."));

		return mapToResponse(allocation);

	}

	public AllocationResponse reallocateEmployee(Long allocationId, AllocationRequest request) {

		Allocation allocation = allocationRepository.findById(allocationId)
				.orElseThrow(() -> new AllocationException("Allocation not found."));

		Employee employee = allocation.getEmployee();
		int currentAllocation = calculateCurrentAllocation(employee) - allocation.getAllocationPercentage();

		if (currentAllocation + request.getAllocationPercentage() > 100) {
			throw new AllocationException("Employee allocation cannot exceed 100%.");
		}

		allocation.setAllocationPercentage(request.getAllocationPercentage());
		allocation.setBillable(request.getBillable());
		allocation.setStartDate(request.getStartDate());
		allocation.setEndDate(request.getEndDate());

		allocationRepository.save(allocation);

		return mapToResponse(allocation);

	}

	public AllocationResponse releaseEmployee(Long id) {

		Allocation allocation = allocationRepository.findById(id)
				.orElseThrow(() -> new AllocationException("Allocation not found."));

		allocation.setStatus(AllocationStatus.RELEASED);

		allocation.setEndDate(java.time.LocalDate.now());

		allocationRepository.save(allocation);

		return mapToResponse(allocation);

	}

	public EmployeeUtilizationResponse getEmployeeUtilization(Long employeeId) {

		Employee employee = employeeRepository.findById(employeeId)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found."));

		int allocation = calculateCurrentAllocation(employee);

		EmployeeUtilizationResponse response = new EmployeeUtilizationResponse();
		response.setEmployeeName(employee.getEmployeeName());
		response.setAllocatedPercentage(allocation);
		response.setBenchPercentage(100 - allocation);

		return response;

	}

}

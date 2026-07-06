package com.demo.spring_erasm.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.demo.spring_erasm.dto.allocation.AllocationRequest;
import com.demo.spring_erasm.dto.allocation.AllocationResponse;
import com.demo.spring_erasm.dto.allocation.EmployeeUtilizationResponse;
import com.demo.spring_erasm.entity.Allocation;
import com.demo.spring_erasm.entity.Employee;
import com.demo.spring_erasm.entity.Project;
import com.demo.spring_erasm.entity.ResourceRequest;
import com.demo.spring_erasm.entity.ResourceRequestDetail;
import com.demo.spring_erasm.entity.Skill;
import com.demo.spring_erasm.enums.AllocationStatus;
import com.demo.spring_erasm.enums.RequestStatus;
import com.demo.spring_erasm.exception.AllocationException;
import com.demo.spring_erasm.repository.AllocationRepository;
import com.demo.spring_erasm.repository.EmployeeRepository;
import com.demo.spring_erasm.repository.ResourceRequestDetailRepository;
import com.demo.spring_erasm.repository.ResourceRequestRepository;

@ExtendWith(MockitoExtension.class)
class AllocationServiceTest {

	@InjectMocks
	private AllocationService allocationService;

	@Mock
	private AllocationRepository allocationRepository;

	@Mock
	private EmployeeRepository employeeRepository;

	@Mock
	private ResourceRequestDetailRepository requestDetailRepository;

	@Mock
	private ResourceRequestRepository requestRepository;

	private Employee buildEmployee() {
		Employee employee = new Employee();
		employee.setEmployeeName("Nithin");
		employee.setEmployeeCode("EMP001");
		return employee;
	}

	private ResourceRequestDetail buildRequestDetail(int requiredCount, int allocatedCount) {
		Skill skill = new Skill("Java", "Java programming");

		Project project = new Project();
		project.setName("ERASM Portal");

		ResourceRequest resourceRequest = new ResourceRequest();
		resourceRequest.setProject(project);
		resourceRequest.setStatus(RequestStatus.APPROVED);
		resourceRequest.setRequestDetails(new ArrayList<>());

		ResourceRequestDetail detail = new ResourceRequestDetail();
		detail.setRequestDetailId(1L);
		detail.setSkill(skill);
		detail.setRequiredCount(requiredCount);
		detail.setAllocatedCount(allocatedCount);
		detail.setResourceRequest(resourceRequest);
		resourceRequest.getRequestDetails().add(detail);

		return detail;
	}

	private AllocationRequest buildAllocationRequest(int percentage) {
		AllocationRequest request = new AllocationRequest();
		request.setEmployeeId(1L);
		request.setRequestDetailId(1L);
		request.setAllocationPercentage(percentage);
		request.setStartDate(LocalDate.of(2026, 7, 1));
		request.setEndDate(LocalDate.of(2026, 12, 31));
		request.setBillable(true);
		return request;
	}

	@Test
	void shouldAllocateEmployee() {
		Employee employee = buildEmployee();
		ResourceRequestDetail detail = buildRequestDetail(2, 0);
		AllocationRequest request = buildAllocationRequest(50);

		when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
		when(requestDetailRepository.findById(1L)).thenReturn(Optional.of(detail));
		when(allocationRepository.findByEmployee(employee)).thenReturn(List.of());
		when(allocationRepository.save(any(Allocation.class))).thenAnswer(invocation -> invocation.getArgument(0));

		AllocationResponse response = allocationService.allocateEmployee(request);

		assertEquals("Nithin", response.getEmployeeName());
		assertEquals(50, response.getAllocationPercentage());
		assertEquals(AllocationStatus.ACTIVE, response.getStatus());
		assertEquals("ERASM Portal", response.getProjectName());
		verify(allocationRepository).save(any(Allocation.class));
	}

	@Test
	void shouldThrowWhenAllocationExceeds100Percent() {
		Employee employee = buildEmployee();
		ResourceRequestDetail detail = buildRequestDetail(5, 0);
		AllocationRequest request = buildAllocationRequest(30);

		Allocation existingAllocation = new Allocation();
		existingAllocation.setAllocationPercentage(80);
		existingAllocation.setStatus(AllocationStatus.ACTIVE);

		when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
		when(requestDetailRepository.findById(1L)).thenReturn(Optional.of(detail));
		when(allocationRepository.findByEmployee(employee)).thenReturn(List.of(existingAllocation));

		assertThrows(AllocationException.class, () -> allocationService.allocateEmployee(request));
	}

	@Test
	void shouldReleaseEmployee() {
		Employee employee = buildEmployee();
		Project project = new Project();
		project.setName("ERASM Portal");

		Skill skill = new Skill("Java", "Java programming");
		ResourceRequestDetail detail = new ResourceRequestDetail();
		detail.setSkill(skill);

		Allocation allocation = new Allocation();
		allocation.setAllocationId(1L);
		allocation.setEmployee(employee);
		allocation.setProject(project);
		allocation.setResourceRequestDetail(detail);
		allocation.setAllocationPercentage(50);
		allocation.setBillable(true);
		allocation.setStartDate(LocalDate.of(2026, 1, 1));
		allocation.setStatus(AllocationStatus.ACTIVE);

		when(allocationRepository.findById(1L)).thenReturn(Optional.of(allocation));
		when(allocationRepository.save(any(Allocation.class))).thenAnswer(invocation -> invocation.getArgument(0));

		AllocationResponse response = allocationService.releaseEmployee(1L);

		assertEquals(AllocationStatus.RELEASED, response.getStatus());
		assertEquals(LocalDate.now(), response.getEndDate());
		verify(allocationRepository).save(allocation);
	}

	@Test
	void shouldReturnUtilization() {
		Employee employee = buildEmployee();

		Allocation active1 = new Allocation();
		active1.setAllocationPercentage(40);
		active1.setStatus(AllocationStatus.ACTIVE);

		Allocation active2 = new Allocation();
		active2.setAllocationPercentage(30);
		active2.setStatus(AllocationStatus.ACTIVE);

		Allocation released = new Allocation();
		released.setAllocationPercentage(20);
		released.setStatus(AllocationStatus.RELEASED);

		when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
		when(allocationRepository.findByEmployee(employee)).thenReturn(List.of(active1, active2, released));

		EmployeeUtilizationResponse response = allocationService.getEmployeeUtilization(1L);

		assertEquals("Nithin", response.getEmployeeName());
		assertEquals(70, response.getAllocatedPercentage());
		assertEquals(30, response.getBenchPercentage());
	}

	@Test
	void shouldThrowWhenAllResourcesAlreadyAllocated() {
		Employee employee = buildEmployee();
		ResourceRequestDetail detail = buildRequestDetail(2, 2);
		AllocationRequest request = buildAllocationRequest(50);

		when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
		when(requestDetailRepository.findById(1L)).thenReturn(Optional.of(detail));

		assertThrows(AllocationException.class, () -> allocationService.allocateEmployee(request));
	}
}

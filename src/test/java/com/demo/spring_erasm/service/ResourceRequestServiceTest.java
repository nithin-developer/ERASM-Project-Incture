package com.demo.spring_erasm.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.demo.spring_erasm.entity.Employee;
import com.demo.spring_erasm.entity.Project;
import com.demo.spring_erasm.entity.ResourceRequest;
import com.demo.spring_erasm.enums.RequestStatus;
import com.demo.spring_erasm.exception.InvalidRequestStatusException;
import com.demo.spring_erasm.repository.EmployeeRepository;
import com.demo.spring_erasm.repository.ProjectRepository;
import com.demo.spring_erasm.repository.ResourceRequestRepository;
import com.demo.spring_erasm.repository.SkillRepository;

@ExtendWith(MockitoExtension.class)
class ResourceRequestServiceTest {

	@InjectMocks
	private ResourceRequestService resourceRequestService;

	@Mock
	private ResourceRequestRepository resourceRequestRepository;

	@Mock
	private EmployeeRepository employeeRepository;

	@Mock
	private ProjectRepository projectRepository;

	@Mock
	private SkillRepository skillRepository;

	private ResourceRequest buildRequest(RequestStatus status) {
		Project project = new Project();
		project.setName("ERASM Portal");

		Employee employee = new Employee();
		employee.setEmployeeName("Nithin");

		ResourceRequest request = new ResourceRequest();
		request.setRequestId(1L);
		request.setProject(project);
		request.setRequestedBy(employee);
		request.setStatus(status);
		request.setRemarks("Need resources");
		request.setRequestDetails(new ArrayList<>());
		return request;
	}

	@Test
	void shouldSubmitRequest() {
		ResourceRequest request = buildRequest(RequestStatus.DRAFT);

		when(resourceRequestRepository.findById(1L)).thenReturn(Optional.of(request));
		when(resourceRequestRepository.save(any(ResourceRequest.class))).thenAnswer(invocation -> invocation.getArgument(0));

		var response = resourceRequestService.submitRequest(1L);

		assertEquals(RequestStatus.SUBMITTED, response.getStatus());
		verify(resourceRequestRepository).save(request);
	}

	@Test
	void shouldApproveRequest() {
		ResourceRequest request = buildRequest(RequestStatus.SUBMITTED);

		when(resourceRequestRepository.findById(1L)).thenReturn(Optional.of(request));
		when(resourceRequestRepository.save(any(ResourceRequest.class))).thenAnswer(invocation -> invocation.getArgument(0));

		var response = resourceRequestService.approveRequest(1L);

		assertEquals(RequestStatus.APPROVED, response.getStatus());
		verify(resourceRequestRepository).save(request);
	}

	@Test
	void shouldRejectRequest() {
		ResourceRequest request = buildRequest(RequestStatus.SUBMITTED);

		when(resourceRequestRepository.findById(1L)).thenReturn(Optional.of(request));
		when(resourceRequestRepository.save(any(ResourceRequest.class))).thenAnswer(invocation -> invocation.getArgument(0));

		var response = resourceRequestService.rejectRequest(1L);

		assertEquals(RequestStatus.REJECTED, response.getStatus());
		verify(resourceRequestRepository).save(request);
	}

	@Test
	void shouldThrowWhenApprovingNonSubmittedRequest() {
		ResourceRequest request = buildRequest(RequestStatus.DRAFT);

		when(resourceRequestRepository.findById(1L)).thenReturn(Optional.of(request));

		assertThrows(InvalidRequestStatusException.class, () -> resourceRequestService.approveRequest(1L));
	}
}

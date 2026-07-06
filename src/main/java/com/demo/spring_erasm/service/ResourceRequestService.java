package com.demo.spring_erasm.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.demo.spring_erasm.dto.common.PageResponse;
import com.demo.spring_erasm.dto.resource_request.ResourceRequestRequest;
import com.demo.spring_erasm.dto.resource_request.ResourceRequestResponse;
import com.demo.spring_erasm.dto.resource_request.ResourceRequestSkillRequest;
import com.demo.spring_erasm.dto.resource_request.ResourceRequestSkillResponse;
import com.demo.spring_erasm.entity.Employee;
import com.demo.spring_erasm.entity.Project;
import com.demo.spring_erasm.entity.ResourceRequest;
import com.demo.spring_erasm.entity.ResourceRequestDetail;
import com.demo.spring_erasm.entity.Skill;
import com.demo.spring_erasm.enums.RequestStatus;
import com.demo.spring_erasm.exception.EmployeeNotFoundException;
import com.demo.spring_erasm.exception.ProjectNotFoundException;
import com.demo.spring_erasm.exception.InvalidRequestStatusException;
import com.demo.spring_erasm.exception.ResourceRequestNotFoundException;
import com.demo.spring_erasm.exception.SkillNotFoundException;
import com.demo.spring_erasm.repository.EmployeeRepository;
import com.demo.spring_erasm.repository.ProjectRepository;
import com.demo.spring_erasm.repository.ResourceRequestRepository;
import com.demo.spring_erasm.repository.SkillRepository;
import com.demo.spring_erasm.utils.SecurityUtils;

@Service
public class ResourceRequestService {

	private final ResourceRequestRepository resourceRequestRepository;
	private final EmployeeRepository employeeRepository;
	private final ProjectRepository projectRepository;
	private final SkillRepository skillRepository;

	public ResourceRequestService(ResourceRequestRepository resourceRequestRepository,
			EmployeeRepository employeeRepository, ProjectRepository projectRepository,
			SkillRepository skillRepository) {

		this.resourceRequestRepository = resourceRequestRepository;
		this.employeeRepository = employeeRepository;
		this.projectRepository = projectRepository;
		this.skillRepository = skillRepository;
	}

	public static ResourceRequestResponse mapToResponse(ResourceRequest request) {

		List<ResourceRequestSkillResponse> skills = request.getRequestDetails().stream()
				.map(ResourceRequestService::mapToSkillResponse).toList();

		ResourceRequestResponse response = new ResourceRequestResponse();
		response.setRequestId(request.getRequestId());
		response.setProjectName(request.getProject().getName());
		response.setRequestedBy(request.getRequestedBy().getEmployeeName());
		response.setStatus(request.getStatus());
		response.setRemarks(request.getRemarks());
		response.setSkills(skills);
		return response;
	}

	private static ResourceRequestSkillResponse mapToSkillResponse(ResourceRequestDetail detail) {

		ResourceRequestSkillResponse response = new ResourceRequestSkillResponse();
		response.setSkillId(detail.getSkill().getSkillId());
		response.setSkillName(detail.getSkill().getName());
		response.setRequiredCount(detail.getRequiredCount());
		response.setAllocatedCount(detail.getAllocatedCount());
		return response;

	}

	public ResourceRequestResponse createRequest(ResourceRequestRequest request) {

		String email = SecurityUtils.getLoggedInUserEmail();

		Employee employee = employeeRepository.findByEmail(email)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found."));

		Project project = projectRepository.findById(request.getProjectId())
				.orElseThrow(() -> new ProjectNotFoundException("Project not found."));

		ResourceRequest resourceRequest = new ResourceRequest();

		resourceRequest.setProject(project);
		resourceRequest.setRequestedBy(employee);
		resourceRequest.setRemarks(request.getRemarks());
		resourceRequest.setStatus(RequestStatus.DRAFT);

		List<ResourceRequestDetail> details = new ArrayList<>();

		for (ResourceRequestSkillRequest skillRequest : request.getSkills()) {

			Skill skill = skillRepository.findById(skillRequest.getSkillId())
					.orElseThrow(() -> new SkillNotFoundException("Skill not found."));

			ResourceRequestDetail detail = new ResourceRequestDetail();

			detail.setResourceRequest(resourceRequest);
			detail.setSkill(skill);
			detail.setRequiredCount(skillRequest.getRequiredCount());
			detail.setAllocatedCount(0);

			details.add(detail);

		}

		resourceRequest.setRequestDetails(details);

		resourceRequestRepository.save(resourceRequest);

		return mapToResponse(resourceRequest);

	}

	public List<ResourceRequestResponse> getAllRequests() {

		return resourceRequestRepository.findAll().stream().map(ResourceRequestService::mapToResponse).toList();

	}

	public PageResponse<ResourceRequestResponse> getResourceRequests(int page, int size, String sortBy,
			String direction, String keyword) {

		Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		Pageable pageable = PageRequest.of(page, size, sort);
		Page<ResourceRequest> requestPage;

		if (keyword == null || keyword.isBlank()) {
			requestPage = resourceRequestRepository.findAll(pageable);
		} else {
			requestPage = resourceRequestRepository
					.findByProject_NameContainingIgnoreCaseOrRequestedBy_EmployeeNameContainingIgnoreCase(keyword,
							keyword, pageable);
		}

		List<ResourceRequestResponse> requests = requestPage.getContent().stream()
				.map(ResourceRequestService::mapToResponse).toList();

		PageResponse<ResourceRequestResponse> response = new PageResponse<>();
		response.setContent(requests);
		response.setPage(requestPage.getNumber());
		response.setSize(requestPage.getSize());
		response.setTotalElements(requestPage.getTotalElements());
		response.setTotalPages(requestPage.getTotalPages());
		response.setFirst(requestPage.isFirst());
		response.setLast(requestPage.isLast());

		return response;

	}

	public ResourceRequestResponse getRequestById(Long id) {

		ResourceRequest request = resourceRequestRepository.findById(id)
				.orElseThrow(() -> new ResourceRequestNotFoundException("Resource request not found."));

		return mapToResponse(request);

	}

	public ResourceRequestResponse updateRequest(Long id, ResourceRequestRequest request) {

		ResourceRequest resourceRequest = resourceRequestRepository.findById(id)
				.orElseThrow(() -> new ResourceRequestNotFoundException("Resource request not found."));

		if (resourceRequest.getStatus() != RequestStatus.DRAFT) {
			throw new IllegalStateException("Only draft requests can be updated.");
		}

		resourceRequest.getRequestDetails().clear();

		resourceRequest.setRemarks(request.getRemarks());

		for (ResourceRequestSkillRequest skillRequest : request.getSkills()) {

			Skill skill = skillRepository.findById(skillRequest.getSkillId())
					.orElseThrow(() -> new SkillNotFoundException("Skill not found."));

			ResourceRequestDetail detail = new ResourceRequestDetail();

			detail.setResourceRequest(resourceRequest);
			detail.setSkill(skill);
			detail.setRequiredCount(skillRequest.getRequiredCount());
			detail.setAllocatedCount(0);

			resourceRequest.getRequestDetails().add(detail);

		}

		resourceRequestRepository.save(resourceRequest);

		return mapToResponse(resourceRequest);

	}

	public void deleteRequest(Long id) {

		ResourceRequest request = resourceRequestRepository.findById(id)
				.orElseThrow(() -> new ResourceRequestNotFoundException("Resource request not found."));

		if (request.getStatus() != RequestStatus.DRAFT) {
			throw new IllegalStateException("Only draft requests can be deleted.");
		}

		resourceRequestRepository.delete(request);

	}

	public ResourceRequestResponse submitRequest(Long id) {

		ResourceRequest request = resourceRequestRepository.findById(id)
				.orElseThrow(() -> new ResourceRequestNotFoundException("Resource request not found."));

		if (request.getStatus() != RequestStatus.DRAFT) {
			throw new InvalidRequestStatusException("Only draft requests can be submitted.");
		}

		request.setStatus(RequestStatus.SUBMITTED);

		resourceRequestRepository.save(request);

		return mapToResponse(request);

	}

	public ResourceRequestResponse approveRequest(Long id) {

		ResourceRequest request = resourceRequestRepository.findById(id)
				.orElseThrow(() -> new ResourceRequestNotFoundException("Resource request not found."));

		if (request.getStatus() != RequestStatus.SUBMITTED) {
			throw new InvalidRequestStatusException("Only submitted requests can be approved.");
		}

		request.setStatus(RequestStatus.APPROVED);

		resourceRequestRepository.save(request);

		return mapToResponse(request);

	}

	public ResourceRequestResponse rejectRequest(Long id) {

		ResourceRequest request = resourceRequestRepository.findById(id)
				.orElseThrow(() -> new ResourceRequestNotFoundException("Resource request not found."));

		if (request.getStatus() != RequestStatus.SUBMITTED) {
			throw new InvalidRequestStatusException("Only submitted requests can be rejected.");
		}

		request.setStatus(RequestStatus.REJECTED);

		resourceRequestRepository.save(request);

		return mapToResponse(request);

	}

	public ResourceRequestResponse allocateRequest(Long id) {

		ResourceRequest request = resourceRequestRepository.findById(id)
				.orElseThrow(() -> new ResourceRequestNotFoundException("Resource request not found."));

		if (request.getStatus() != RequestStatus.APPROVED) {
			throw new InvalidRequestStatusException("Only approved requests can be allocated.");
		}

		request.setStatus(RequestStatus.ALLOCATED);

		resourceRequestRepository.save(request);

		return mapToResponse(request);

	}

	public ResourceRequestResponse completeRequest(Long id) {

		ResourceRequest request = resourceRequestRepository.findById(id)
				.orElseThrow(() -> new ResourceRequestNotFoundException("Resource request not found."));

		if (request.getStatus() != RequestStatus.ALLOCATED) {
			throw new InvalidRequestStatusException("Only allocated requests can be completed.");
		}

		request.setStatus(RequestStatus.COMPLETED);

		resourceRequestRepository.save(request);

		return mapToResponse(request);

	}
}

package com.demo.spring_erasm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.spring_erasm.dto.dashboard.DashboardResponse;
import com.demo.spring_erasm.enums.AllocationStatus;
import com.demo.spring_erasm.enums.RequestStatus;
import com.demo.spring_erasm.repository.AllocationRepository;
import com.demo.spring_erasm.repository.EmployeeRepository;
import com.demo.spring_erasm.repository.ProjectRepository;
import com.demo.spring_erasm.repository.ResourceRequestRepository;
import com.demo.spring_erasm.repository.SkillRepository;

@Service
public class DashboardService {

	@Autowired
	private EmployeeRepository employeeRepository;
	@Autowired
	private ProjectRepository projectRepository;
	@Autowired
	private ResourceRequestRepository requestRepository;
	@Autowired
	private AllocationRepository allocationRepository;
	@Autowired
	private SkillRepository skillRepository;

	public DashboardResponse getDashboard() {

		long totalEmployees = employeeRepository.count();
		long totalProjects = projectRepository.count();
		long totalSkills = skillRepository.count();
 
		long pendingRequests = requestRepository.countByStatus(RequestStatus.SUBMITTED);
		long approvedRequests = requestRepository.countByStatus(RequestStatus.APPROVED);
		long activeAllocations = allocationRepository.countByStatus(AllocationStatus.ACTIVE);

		long benchEmployees = employeeRepository.findAll().stream()
				.filter(employee -> allocationRepository.findByEmployee(employee).stream()
						.noneMatch(allocation -> allocation.getStatus() == AllocationStatus.ACTIVE))
				.count();

		DashboardResponse response = new DashboardResponse();
		response.setTotalEmployees(totalEmployees);
		response.setTotalProjects(totalProjects);
		response.setTotalSkills(totalSkills);
		response.setPendingRequests(pendingRequests);
		response.setApprovedRequests(approvedRequests);
		response.setActiveAllocations(activeAllocations);
		response.setBenchEmployees(benchEmployees);

		return response;
	}
}

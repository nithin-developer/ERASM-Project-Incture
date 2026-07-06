package com.demo.spring_erasm.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.spring_erasm.entity.Employee;
import com.demo.spring_erasm.entity.ResourceRequest;
import com.demo.spring_erasm.enums.RequestStatus;

@Repository
public interface ResourceRequestRepository extends JpaRepository<ResourceRequest, Long> {

	List<ResourceRequest> findByRequestedBy(Employee employee);

	List<ResourceRequest> findByStatus(RequestStatus status);

	long countByStatus(RequestStatus status);

	List<ResourceRequest> findByProjectProjectId(Long projectId);

	Page<ResourceRequest> findAll(Pageable pageable);

	Page<ResourceRequest> findByProject_NameContainingIgnoreCaseOrRequestedBy_EmployeeNameContainingIgnoreCase(
			String projectName, String requestedByName, Pageable pageable);

	Page<ResourceRequest> findByProject_NameContainingIgnoreCase(String projectName, Pageable pageable);

	Page<ResourceRequest> findByRequestedBy_EmployeeNameContainingIgnoreCase(String requestedByName, Pageable pageable);

}
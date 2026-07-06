package com.demo.spring_erasm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.spring_erasm.entity.Allocation;
import com.demo.spring_erasm.entity.Employee;
import com.demo.spring_erasm.entity.Project;
import com.demo.spring_erasm.entity.ResourceRequestDetail;
import com.demo.spring_erasm.enums.AllocationStatus;

@Repository
public interface AllocationRepository extends JpaRepository<Allocation, Long> {

	List<Allocation> findByEmployee(Employee employee);

	List<Allocation> findByProject(Project project);

	List<Allocation> findByStatus(AllocationStatus status);

	List<Allocation> findByResourceRequestDetail(ResourceRequestDetail requestDetail);

	long countByStatus(AllocationStatus status);
}
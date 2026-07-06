package com.demo.spring_erasm.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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

	Page<Allocation> findAll(Pageable pageable);

	@Query("""
			SELECT a
			FROM Allocation a
			WHERE
				LOWER(a.employee.employeeName) LIKE LOWER(CONCAT('%', :keyword, '%'))
				OR LOWER(a.employee.employeeCode) LIKE LOWER(CONCAT('%', :keyword, '%'))
				OR LOWER(a.project.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
				OR LOWER(a.resourceRequestDetail.skill.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
			""")
	Page<Allocation> searchAllocations(@Param("keyword") String keyword, Pageable pageable);

	long countByStatus(AllocationStatus status);
}
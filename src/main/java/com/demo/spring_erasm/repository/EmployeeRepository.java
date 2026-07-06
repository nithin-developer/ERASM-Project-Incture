package com.demo.spring_erasm.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.spring_erasm.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	boolean existsByEmployeeCode(String employeeCode);

	Optional<Employee> findByEmail(String email);

	Page<Employee> findAll(Pageable pageable);

	Page<Employee> findByEmployeeNameContainingIgnoreCaseOrDepartmentContainingIgnoreCaseOrDesignationContainingIgnoreCase(
			String employeeName, String department, String designation, Pageable pageable);

	Page<Employee> findByEmployeeNameContainingIgnoreCase(String employeeName, Pageable pageable);

	Page<Employee> findByDepartmentContainingIgnoreCase(String department, Pageable pageable);

	Page<Employee> findByDesignationContainingIgnoreCase(String designation, Pageable pageable);
}

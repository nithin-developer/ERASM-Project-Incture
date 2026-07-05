package com.demo.spring_erasm.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.spring_erasm.entity.Certification;
import com.demo.spring_erasm.entity.Employee;

@Repository
public interface CertificationRepository extends JpaRepository<Certification, Long> {

	List<Certification> findByEmployee(Employee employee);

	Optional<Certification> findByCertificationIdAndEmployee(Long certificationId, Employee employee);
}
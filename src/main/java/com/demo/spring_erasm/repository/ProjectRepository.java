package com.demo.spring_erasm.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.spring_erasm.entity.Project;
import com.demo.spring_erasm.enums.ProjectStatus;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

	Optional<Project> findByName(String projectName);

	boolean existsByName(String projectName);

	Page<Project> findAll(Pageable pageable);

	Page<Project> findByNameContainingIgnoreCaseOrClientNameContainingIgnoreCase(String projectName,
			String clientName, Pageable pageable);

	Page<Project> findByNameContainingIgnoreCase(String projectName, Pageable pageable);

	Page<Project> findByClientNameContainingIgnoreCase(String clientName, Pageable pageable);
}
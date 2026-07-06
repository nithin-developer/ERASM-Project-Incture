package com.demo.spring_erasm.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.spring_erasm.entity.Project;
import com.demo.spring_erasm.enums.ProjectStatus;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

	Optional<Project> findByName(String projectName);

	boolean existsByName(String projectName);
	
	long countByStatus(ProjectStatus status);
}
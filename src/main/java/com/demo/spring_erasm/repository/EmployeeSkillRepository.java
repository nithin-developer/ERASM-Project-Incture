package com.demo.spring_erasm.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.spring_erasm.entity.Employee;
import com.demo.spring_erasm.entity.EmployeeSkill;
import com.demo.spring_erasm.entity.Skill;

@Repository
public interface EmployeeSkillRepository extends JpaRepository<EmployeeSkill, Long> {

    List<EmployeeSkill> findByEmployee(Employee employee);

    Optional<EmployeeSkill> findByEmployeeSkillIdAndEmployee(Long employeeSkillId, Employee employee);

    boolean existsByEmployeeAndSkill(Employee employee, Skill skill);
}
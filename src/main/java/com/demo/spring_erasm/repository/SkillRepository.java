package com.demo.spring_erasm.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.spring_erasm.dto.report.SkillInventoryReportResponse;
import com.demo.spring_erasm.entity.Skill;

@Repository
public interface SkillRepository extends JpaRepository<Skill, Long> {

    Optional<Skill> findByName(String skillName);

    boolean existsByName(String skillName);

    @Query("""
            select new com.demo.spring_erasm.dto.report.SkillInventoryReportResponse(
                skill.name,
                count(distinct employeeSkill.employee.employeeId))
            from Skill skill
            left join EmployeeSkill employeeSkill on employeeSkill.skill = skill
            group by skill.skillId, skill.name
            order by skill.name
            """)
    List<SkillInventoryReportResponse> findSkillInventoryReport();
}
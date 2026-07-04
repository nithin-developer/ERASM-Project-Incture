package com.demo.spring_erasm.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.spring_erasm.entity.Role;
import com.demo.spring_erasm.enums.RoleName;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

	Optional<Role> findByRoleName(RoleName roleName);

	boolean existsByRoleName(RoleName roleName);

}

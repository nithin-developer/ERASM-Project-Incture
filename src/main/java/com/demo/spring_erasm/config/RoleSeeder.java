package com.demo.spring_erasm.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.demo.spring_erasm.entity.Role;
import com.demo.spring_erasm.enums.RoleName;
import com.demo.spring_erasm.repository.RoleRepository;

@Component
public class RoleSeeder implements CommandLineRunner {

	private final RoleRepository roleRepository;

	public RoleSeeder(RoleRepository roleRepository) {
		this.roleRepository = roleRepository;
	}

	@Override
	public void run(String... args) throws Exception {

		createRole(RoleName.ADMIN, "System Administrator");
		createRole(RoleName.DELIVERY_MANAGER, "Delivery Manager");
		createRole(RoleName.RESOURCE_MANAGER, "Resource Manager");
		createRole(RoleName.EMPLOYEE, "Employee");
		createRole(RoleName.AUDITOR, "Auditor");
	}

	private void createRole(RoleName roleName, String description) {

		if (!roleRepository.existsByRoleName(roleName)) {

			Role role = new Role();
			role.setRoleName(roleName);
			role.setDescription(description);

			roleRepository.save(role);

			System.out.println(roleName + " role created.");
		}

	}

}

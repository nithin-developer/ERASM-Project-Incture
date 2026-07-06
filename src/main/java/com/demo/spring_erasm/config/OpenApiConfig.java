package com.demo.spring_erasm.config;

import java.beans.BeanProperty;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class OpenApiConfig {

	@BeanProperty
	OpenAPI openAPI() {

		final String securitySchemeName = "Bearer Authentication";

		return new OpenAPI()

				.info(new Info()

						.title("Enterprise Resource Allocation Management System API")

						.description("""
								REST APIs for Enterprise Resource Allocation
								Management System developed using Spring Boot.
								""")

						.version("1.0")

						.contact(new Contact()

								.name("Nithin Kumar K")

								.email("nithinkumar6364@gmail.com"))

						.license(new License()

								.name("MIT License")))

				.addSecurityItem(new SecurityRequirement().addList(securitySchemeName))

				.components(new Components()

						.addSecuritySchemes(securitySchemeName,

								new SecurityScheme()

										.name(securitySchemeName)

										.type(SecurityScheme.Type.HTTP)

										.scheme("bearer")

										.bearerFormat("JWT")));

	}

}

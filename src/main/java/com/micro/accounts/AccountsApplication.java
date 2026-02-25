package com.micro.accounts;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@OpenAPIDefinition(
		info = @Info(
				title = "Accounts Microservices REST API Documentation",
				description = "FUN BANK Accounts Microservices REST API Documentation",
				version = "v2",
				contact = @Contact(
						name = "Gargi Bardeo",
						email = "gargibardeo3@gmail.com",
						url = "www.google.com"
				),
				license = @License(
						name = "Licence KP",
						url = "www.licence.com"
				)
		),
		externalDocs = @ExternalDocumentation(
				description = "FUN BANK Accounts Microservices REST API Documentation",
				url = "www.google.com"
		)
		)
public class AccountsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountsApplication.class, args);
	}

}

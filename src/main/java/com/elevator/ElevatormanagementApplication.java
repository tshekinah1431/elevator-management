package com.elevator;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication

@EnableScheduling
@OpenAPIDefinition(
		info = @Info(
				description = "Elevator Management API documentation",
				version = "1.0.0",
				title = "Elevator Management  System REST API documenation",
				contact = @Contact(
					name = "Shekinah",
					url = "https://elevator-management-system.com",
					email = "tshekinah@gmail.com"
				)
			)
)
public class ElevatormanagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(ElevatormanagementApplication.class, args);
	}

}

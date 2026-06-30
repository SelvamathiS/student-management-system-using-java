package com.example.Springbootproject1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Springbootproject1Application {

	public static void main(String[] args) {
		SpringApplication.run(Springbootproject1Application.class, args);
	}

}
/*Spring Boot Starters-web (Core)
These bring in all the basic dependencies for specific functionality.

spring-boot-h2console
Provides H2 database web console for in-browser database access.
Usually used with in-memory H2 database for testing or prototyping.
spring-boot-starter-data-jpa
Adds Spring Data JPA for ORM support (Hibernate under the hood).
Includes dependencies like spring-data-jpa and hibernate-core.
spring-boot-starter-thymeleaf
Adds Thymeleaf template engine for rendering HTML views.*/
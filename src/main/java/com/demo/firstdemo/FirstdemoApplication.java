package com.demo.firstdemo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan

public class FirstdemoApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(FirstdemoApplication.class, args);
	}

	// Constructor Injection
	public FirstdemoApplication(UserService userService) {
		this.userService = userService;
	}
	
	private final UserService userService;

	@Override
	public void run(String... args) throws Exception {
		userService.saveUser("Kamran");
	}
}

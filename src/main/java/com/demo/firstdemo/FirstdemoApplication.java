package com.demo.firstdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan

public class FirstdemoApplication {
	public static void main(String[] args) {
		SpringApplication.run(FirstdemoApplication.class, args);
	}
}

package com.example.mekan_map;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

// Exclude the default security configuration
@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
public class MekanMapApplication {

	public static void main(String[] args) {
		SpringApplication.run(MekanMapApplication.class, args);
	}
}

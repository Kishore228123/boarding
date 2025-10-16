package com.app.boarding;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@SpringBootApplication
@EnableMethodSecurity
@EnableScheduling
public class BoardingApplication {

	public static void main(String[] args) {
		SpringApplication.run(BoardingApplication.class, args);
		System.out.println("Hello");
		// Use main() method or online tool
        // System.out.println(new BCryptPasswordEncoder().encode("K@333"));
	}
}

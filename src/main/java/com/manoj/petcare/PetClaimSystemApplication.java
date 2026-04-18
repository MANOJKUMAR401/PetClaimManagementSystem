package com.manoj.petcare;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication //contains @Configuration , @EnableAutoConfiguration , @ComponentScan 
public class PetClaimSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(PetClaimSystemApplication.class, args);
		System.out.println("PetClaim System Started...");
	}
	

}

//@SpringBootApplication = Configuration + AutoConfig + ComponentScan
//SpringApplication.run() = starts Spring Boot + embedded server + context
//main() = entry point of application
package com.rikkei.hospitalweb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class HospitalWebApplication {

	private static final Logger logger = LoggerFactory.getLogger(HospitalWebApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(HospitalWebApplication.class, args);
	}

	@Bean
	CommandLineRunner startupLogger() {
		return args -> logger.info("Hospital Web Service is ready on Embedded Tomcat!");
	}

}

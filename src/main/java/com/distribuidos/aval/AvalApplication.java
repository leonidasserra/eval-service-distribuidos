package com.distribuidos.aval;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class AvalApplication {

	public static void main(String[] args) {
		SpringApplication.run(AvalApplication.class, args);
	}

}

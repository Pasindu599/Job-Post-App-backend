package com.jobapp.companymic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class CompanymicApplication {

	public static void main(String[] args) {
		SpringApplication.run(CompanymicApplication.class, args);
	}

}

package com.jobapp.jobappmic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class JobappmicApplication {

	public static void main(String[] args) {
		SpringApplication.run(JobappmicApplication.class, args);
	}

}

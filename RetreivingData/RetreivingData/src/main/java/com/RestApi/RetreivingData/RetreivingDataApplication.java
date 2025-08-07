package com.RestApi.RetreivingData;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.RestApi.RetreivingData")
public class RetreivingDataApplication {

	public static void main(String[] args) {
		SpringApplication.run(RetreivingDataApplication.class, args);
	}

}

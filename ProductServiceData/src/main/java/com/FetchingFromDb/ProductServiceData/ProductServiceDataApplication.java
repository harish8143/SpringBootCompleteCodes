package com.FetchingFromDb.ProductServiceData;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.FetchingFromDb.ProductServiceData.Repository")
public class ProductServiceDataApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductServiceDataApplication.class, args);
	}

}

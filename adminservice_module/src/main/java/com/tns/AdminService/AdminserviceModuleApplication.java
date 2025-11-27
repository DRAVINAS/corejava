package com.tns.AdminService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"com.tns.AdminService", "com.tns.mallservice"})
@EnableJpaRepositories(basePackages = {
    "com.tns.AdminService.repository",
    "com.tns.mallservice.repository"
})
@EntityScan(basePackages = {
    "com.tns.AdminService",
    "com.tns.mallservice.entity"
})
public class AdminserviceModuleApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdminserviceModuleApplication.class, args);
	}
}
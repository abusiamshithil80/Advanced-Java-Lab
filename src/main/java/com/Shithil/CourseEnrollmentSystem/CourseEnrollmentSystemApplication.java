package com.Shithil.CourseEnrollmentSystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.Shithil.CourseEnrollmentSystem", "Api", "Service", "Domain", "Repository"})
public class CourseEnrollmentSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(CourseEnrollmentSystemApplication.class, args);
	}

}

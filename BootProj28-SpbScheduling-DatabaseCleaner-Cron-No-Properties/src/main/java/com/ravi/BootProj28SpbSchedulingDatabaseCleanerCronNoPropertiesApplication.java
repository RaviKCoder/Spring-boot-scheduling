package com.ravi;

import java.util.Date;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class BootProj28SpbSchedulingDatabaseCleanerCronNoPropertiesApplication {

	public static void main(String[] args) {
		SpringApplication.run(BootProj28SpbSchedulingDatabaseCleanerCronNoPropertiesApplication.class, args);
		System.out.println("App started at: "+new Date());
	}
}

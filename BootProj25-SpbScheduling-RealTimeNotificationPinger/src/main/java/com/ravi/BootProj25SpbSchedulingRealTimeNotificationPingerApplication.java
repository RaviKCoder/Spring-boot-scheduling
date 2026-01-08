package com.ravi;

import java.time.LocalDateTime;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class BootProj25SpbSchedulingRealTimeNotificationPingerApplication {

	public static void main(String[] args) {
		SpringApplication.run(BootProj25SpbSchedulingRealTimeNotificationPingerApplication.class, args);
		
		System.out.println("Application start at: "+LocalDateTime.now());
	}

}

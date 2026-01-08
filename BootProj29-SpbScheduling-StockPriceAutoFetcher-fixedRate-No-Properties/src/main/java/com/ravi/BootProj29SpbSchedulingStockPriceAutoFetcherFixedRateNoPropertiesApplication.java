package com.ravi;

import java.util.Date;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class BootProj29SpbSchedulingStockPriceAutoFetcherFixedRateNoPropertiesApplication {

	public static void main(String[] args) {
		SpringApplication.run(BootProj29SpbSchedulingStockPriceAutoFetcherFixedRateNoPropertiesApplication.class, args);
	System.out.println("Application started at: "+new Date());
	
	}

}

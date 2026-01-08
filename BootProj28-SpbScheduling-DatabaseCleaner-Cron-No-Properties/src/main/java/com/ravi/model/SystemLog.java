package com.ravi.model;

import java.util.Date;

import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
public class SystemLog {

	int logId;

	String message;

	Date timestamp;
	
}

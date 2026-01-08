package com.ravi.model;

import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
public class Reminder {

	int id;

	String userEmail;

	String message;

	
}

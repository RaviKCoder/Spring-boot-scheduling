package com.ravi.service;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.ravi.model.Reminder;

@Component
public class ReminderScheduler implements ReminderService {
	
	@Autowired
	Reminder reminder;

	@Override
	 @Scheduled(cron = "50 22 11 * * *")
	public void sendMorningReminder() {
		
		reminder.setId(101);
		reminder.setUserEmail("ravikumar@gmail.com");
		reminder.setMessage("I am reminding you.");
		
		System.out.println("Reminding at: "+new Date());
		System.out.println("Sending reminder to <"+reminder.getUserEmail() +">: <"+reminder.getMessage()+">");

	}

	@Override
	@Scheduled(cron = "50 22 11 * * *")
	public void sendEveningReminder() {
		
		System.out.println("Reminding at: "+new Date());
		System.out.println("Sending reminder to <"+reminder.getUserEmail() +">: <"+reminder.getMessage()+">");

	}
}

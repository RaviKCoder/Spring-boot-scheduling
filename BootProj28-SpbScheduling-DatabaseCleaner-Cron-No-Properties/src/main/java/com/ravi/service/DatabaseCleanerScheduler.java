package com.ravi.service;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.ravi.model.SystemLog;

@Component
public class DatabaseCleanerScheduler implements LogCleanerService {

	@Autowired
	SystemLog systemLog;
	
	
	@Override
	public void cleanOldLogs() {
		systemLog.setLogId(101);
		systemLog.setMessage("hey");
		systemLog.setTimestamp(new Date());
		
		System.out.println("id: "+systemLog.getLogId()+" message: "+systemLog.getMessage()+" timestamp: "+systemLog.getTimestamp());
	}
	
	@Scheduled(cron = "0 0/1 * * * *")
	public void caller() {
		cleanOldLogs();
	}

}

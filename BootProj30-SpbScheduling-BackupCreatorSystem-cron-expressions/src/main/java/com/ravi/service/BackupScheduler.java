package com.ravi.service;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.ravi.model.BackupInfo;

@Component
public class BackupScheduler implements BackupService {

	@Autowired
	BackupInfo backupInfo;
	
	
	@Override
	@Scheduled(cron = "0 5 15 * * *")
	public void createMorningBackup() {
		backupInfo.setBackupId(101);
		backupInfo.setFileName("xyz");
		backupInfo.setBackupTime(new Date());
		
		System.out.println("Backup created: <"+backupInfo.getFileName()+"> at <"+backupInfo.getBackupTime()+">");

	}

	@Override
	@Scheduled(cron = "0 6 15 * * *")
	public void createNightBackup() {
		
		System.out.println("Backup created: <"+backupInfo.getFileName()+"> at <"+backupInfo.getBackupTime()+">");
	}

}

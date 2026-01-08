package com.ravi.model;

import java.util.Date;

import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
public class BackupInfo {

	int backupId;

	String fileName;

	Date backupTime;
}

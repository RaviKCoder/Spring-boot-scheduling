package com.ravi.scheduler;


import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.ravi.model.DailyReport;
import com.ravi.service.ReportService;
@Component
public class Scheduler implements ReportService {

	@Autowired
	DailyReport dailyReport;
	
	@Override
	@Scheduled(fixedRate = 7000)
	public void generateReport() {
		dailyReport.setReportId(101);
		dailyReport.setTitle("xyz");
		dailyReport.setGeneratedTime(new Date());
		System.out.println("Report generated at: "+new Date());
		System.out.println("id: "+dailyReport.getReportId()+" Title: "+dailyReport.getTitle()+"   generated time: "+dailyReport.getGeneratedTime());
		
		
	}
}

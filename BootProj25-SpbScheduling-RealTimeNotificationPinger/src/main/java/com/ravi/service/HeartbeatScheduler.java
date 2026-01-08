package com.ravi.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.ravi.model.Heartbeat;

@Component
public class HeartbeatScheduler implements HeartbeatService {
	
	@Autowired
	Heartbeat heartbeat;
	
	@Override
	@Scheduled(fixedDelay = 3000)
	public void sendPing() {
		heartbeat.setId(101);
		heartbeat.setStatus("Good");
		heartbeat.setTimestamp(LocalDateTime.now());
		
		System.out.println("Sending ping at: "+LocalDateTime.now()+"  id: "+heartbeat.getId()+" Status: "+heartbeat.getStatus()+" TimeStamp: "+heartbeat.getTimestamp());
		
	}	
}

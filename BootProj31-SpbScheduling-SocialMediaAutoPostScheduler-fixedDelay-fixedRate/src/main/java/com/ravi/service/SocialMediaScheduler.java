package com.ravi.service;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.ravi.model.SocialPost;

@Component
public class SocialMediaScheduler implements SocialMediaService {

	@Autowired
	
	SocialPost socialPost;
	
	
	@Override
	@Scheduled(fixedDelay = 6000)
	public void autoPostContent() {
		socialPost.setPostId(101);
		socialPost.setContent("www.xyz.com");
		socialPost.setPostedTime(new Date());
		socialPost.setLikes(500);
		socialPost.setShares(1000);
		
		System.out.println("New post published at <"+socialPost.getPostedTime()+">");
	}

	@Override
	@Scheduled(fixedRate = 8000)
	public void checkEngagement() {
		System.out.println("Checked engagement at <"+socialPost.getPostedTime()+">");
	}

}

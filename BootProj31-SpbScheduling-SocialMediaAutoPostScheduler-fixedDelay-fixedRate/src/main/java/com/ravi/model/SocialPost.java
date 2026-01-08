package com.ravi.model;

import java.util.Date;

import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
public class SocialPost {

	int postId;

	String content;

	Date postedTime;

	int likes;

	int shares;
	
}

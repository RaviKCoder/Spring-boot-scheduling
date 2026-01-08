package com.ravi.model;

import java.util.Date;

import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
public class StockPrice {

	int stockId;

	String stockName;

	double currentPrice;

	Date fetchedTime;
	
}

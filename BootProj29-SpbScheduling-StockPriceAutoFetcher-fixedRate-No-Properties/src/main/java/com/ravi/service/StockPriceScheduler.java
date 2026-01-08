package com.ravi.service;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.ravi.model.StockPrice;

@Component
public class StockPriceScheduler implements StockService {

	@Autowired
	StockPrice stockPrice;
	
	
	@Override
	@Scheduled(fixedRate = 4000)
	public void fetchLatestPrice() {
		stockPrice.setStockId(101);
		stockPrice.setStockName("b001");
		stockPrice.setFetchedTime(new Date());
		stockPrice.setCurrentPrice(100000.0);
		
		System.out.println("Fetched price for <"+stockPrice.getCurrentPrice()+"> at <"+stockPrice.getFetchedTime()+">");
	}

}

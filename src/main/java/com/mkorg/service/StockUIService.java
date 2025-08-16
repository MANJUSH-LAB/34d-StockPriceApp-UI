package com.mkorg.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class StockUIService {
	
public String getTotalStockPrice(String companyName, Integer quantity) {
	
	String REST_ENDPOINT = "http://localhost:2222/{companyName}/{quantity}";
	
	//using web client
	
	WebClient webClient = WebClient.create();
	String response = webClient.get()
			.uri(REST_ENDPOINT, companyName, quantity)
			.retrieve()
			.bodyToMono(String.class)
			.block();
	
	return response;
	
}
	
	
	
}

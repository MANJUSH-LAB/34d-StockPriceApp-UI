package com.mkorg.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpServletRequest;

import com.mkorg.service.StockUIService;

import org.springframework.ui.Model;


@Controller
public class StockUiController {

	@Autowired
	private StockUIService service;

	@GetMapping(value = "/")
	public String loadform() {

		return "index";
	}

	@GetMapping(value = "/getTotalCost")
	public String getTotalCost(HttpServletRequest req, Model model) {

		String companyName = 
				req.getParameter("companyName");
		String quantity = 
				req.getParameter("quantity");
		
		String response = 
				service.getTotalStockPrice(companyName, Integer.parseInt(quantity));
	
						model.addAttribute("msg",response);
						return "index";
	}
	

}

package com.resturant.controller;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.resturant.dto.SalesDTO;
import com.resturant.entity.SalesDetails;
import com.resturant.service.SalesDetailsService;

@RestController
@RequestMapping("/sales-report")
public class SalesDetailsController {
	
	@Autowired
	private SalesDetailsService detailsService;
	
	@PostMapping
	public SalesDetails savePurchaseDetails(@RequestBody SalesDetails salesDetails) {
		return detailsService.saveDetails(salesDetails);
		
	}
	
	@GetMapping
	public List<SalesDTO> viewSalesDetails(){
		return detailsService.showDetails();
	}
	
	@GetMapping("/filter/price")
	public List<SalesDetails> filterByPrice(@RequestParam Double price){
		return detailsService.priceFilter(price);
	}
	
	@GetMapping("/filter/quantity")
	public List<SalesDetails> filterByPrice(@RequestParam Integer quantity){
		return detailsService.qtyFilter(quantity);
	}
	
	@GetMapping("/filter/date")
	public List<SalesDetails> filterByPrice(@RequestParam Date date){
		return detailsService.dateFilter(date);
	}
	
	
	
	

}

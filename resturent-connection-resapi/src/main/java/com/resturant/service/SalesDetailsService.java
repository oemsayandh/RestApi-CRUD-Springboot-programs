package com.resturant.service;

import java.sql.Date;
import java.util.List;

import com.resturant.dto.SalesDTO;
import com.resturant.entity.SalesDetails;

public interface SalesDetailsService {
	
	SalesDetails saveDetails(SalesDetails salesDetails);
	
	List<SalesDTO> showDetails();
	
	List<SalesDetails> priceFilter(Double price);
	
	List<SalesDetails> qtyFilter(Integer quantity);
	
	List<SalesDetails> dateFilter(Date date);
	
	
	

}

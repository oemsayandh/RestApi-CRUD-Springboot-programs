package com.resturant.service;

import java.util.List;

import com.resturant.entity.SalesDetails;

public interface SalesDetailsService {
	
	SalesDetails saveDetails(SalesDetails salesDetails);
	
	List<SalesDetails> showDetails();

}

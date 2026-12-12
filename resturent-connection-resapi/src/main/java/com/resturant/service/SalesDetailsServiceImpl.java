package com.resturant.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.resturant.entity.SalesDetails;
import com.resturant.repository.SalesDetailsRepository;

@Service
public class SalesDetailsServiceImpl implements SalesDetailsService{
	
	private final SalesDetailsRepository salesDetailsRepository;
	
	public SalesDetailsServiceImpl(SalesDetailsRepository salesDetailsRepository) {
		this.salesDetailsRepository = salesDetailsRepository;
	}

	@Override
	public SalesDetails saveDetails(SalesDetails salesDetails) {
		return salesDetailsRepository.save(salesDetails);
		
	}

	@Override
	public List<SalesDetails> showDetails() {
		return salesDetailsRepository.findAll();
	}
	
	

}

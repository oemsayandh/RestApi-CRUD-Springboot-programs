package com.resturant.service;

import java.sql.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.resturant.dto.SalesDTO;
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
	public List<SalesDTO> showDetails() {
		return salesDetailsRepository.getSalesDetails();
	}

	@Override
	public List<SalesDetails> priceFilter(Double price) {
		
		return salesDetailsRepository.findBySalesDetails_PriceLessThanEqual(price);
	}

	@Override
	public List<SalesDetails> qtyFilter(Integer quantity) {
		return salesDetailsRepository.findBySalesDetails_QuantityLessThanEqual(quantity);
	}

	@Override
	public List<SalesDetails> dateFilter(Date date) {
		return salesDetailsRepository.findByDate(date);
	}


	
	

}

package com.resturant.repository;

import java.sql.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.resturant.dto.SalesDTO;
import com.resturant.entity.SalesDetails;


public interface SalesDetailsRepository extends JpaRepository<SalesDetails, Long> {
	
	List<SalesDetails> findBySalesDetails_PriceLessThanEqual(Double price);
	
	List<SalesDetails> findBySalesDetails_QuantityLessThanEqual(Integer quantity);
	
	List<SalesDetails> findByDate(Date date);
	
	@Query("SELECT new com.resturant.dto.SalesDTO(" +
			   "s.salesDetails.customer.customerId, " +
		       "s.salesDetails.customer.customerName, " +
		       "s.salesDetails.price, " +
		       "s.salesDetails.quantity, " +
		       "s.date) " +
		       "FROM SalesDetails s")
		List<SalesDTO> getSalesDetails();
	
	
	
}

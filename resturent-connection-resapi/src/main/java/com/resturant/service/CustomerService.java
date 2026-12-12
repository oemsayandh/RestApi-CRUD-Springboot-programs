package com.resturant.service;

import java.util.List;

import com.resturant.entity.Customer;

public interface CustomerService {
	
	Customer saveCustomerDeatils(Customer customer);
	
	List<Customer> showAllCustomers();
	
	Customer pickCustomerById(Long customerId);

}

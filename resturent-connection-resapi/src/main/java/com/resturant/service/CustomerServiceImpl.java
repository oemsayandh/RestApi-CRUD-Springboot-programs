package com.resturant.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.resturant.entity.Customer;
import com.resturant.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService{
	private CustomerRepository customerRepository;
	@Autowired
	public void setCustomerRepository(CustomerRepository customerRepository) {
		this.customerRepository = customerRepository;
	}
	@Override
	public Customer saveCustomerDeatils(Customer customer) {
		return customerRepository.save(customer);
	}
	@Override
	public List<Customer> showAllCustomers() {
		return customerRepository.findAll();
	}
	@Override
	public Customer pickCustomerById(Long customerId) {
		return customerRepository.findById(customerId).orElseThrow(()-> new
				ResponseStatusException(HttpStatus.NOT_FOUND,"id not valid "+customerId));
	}


	



}

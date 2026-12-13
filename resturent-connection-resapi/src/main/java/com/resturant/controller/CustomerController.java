package com.resturant.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.resturant.entity.Customer;
import com.resturant.service.CustomerService;

@RestController
@RequestMapping("/customer")
public class CustomerController {
	
	@Autowired
	private CustomerService customerService;
	
	@GetMapping
	public List<Customer> showDetails() {
		return customerService.showAllCustomers();
		
	}
	@GetMapping("/{customerId}")
	public Customer selectCustomerById(@PathVariable Long customerId) {
		return customerService.pickCustomerById(customerId);
	}
	@PostMapping
	public Customer addCustomerDetails(@RequestBody Customer customer) {
		return customerService.saveCustomerDeatils(customer);
	}
	

}

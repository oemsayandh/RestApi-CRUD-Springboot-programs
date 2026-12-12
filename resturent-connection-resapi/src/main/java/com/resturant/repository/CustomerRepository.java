package com.resturant.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resturant.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long>{

}

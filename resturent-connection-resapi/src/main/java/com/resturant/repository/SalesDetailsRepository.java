package com.resturant.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resturant.entity.SalesDetails;

public interface SalesDetailsRepository extends JpaRepository<SalesDetails, Long> {

}

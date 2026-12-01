package com.company.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.company.entity.Cars;


public interface CarsRepository extends JpaRepository<Cars, Long>{
	
	public List<Cars> findByBrandIgnoreCase(String brand);
	
	public List<Cars> findByNameIgnoreCase(String name);
	
	public List<Cars> findByYearIsGreaterThanEqual(Integer year,Cars cars);

}

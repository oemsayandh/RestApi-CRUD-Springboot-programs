package com.company.service;

import java.util.List;

import com.company.entity.Cars;

public interface CarsService {
	
	public Cars saveDetails(Cars cars);
	
	public List<Cars> showAll();
	
	public Cars pickByIdUpdate(Long id);
	
	public Cars deleteById(Long id);
	
	public List<Cars> findByBrand(String brand);
	
	public List<Cars> findByName(String name);
	
	public List<Cars> findByYearAndGreater(Integer year,Cars cars);
	

}

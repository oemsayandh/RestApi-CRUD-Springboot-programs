package com.company.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.company.entity.Cars;
import com.company.repository.CarsRepository;

@Service
public class CarsServiceimpl implements CarsService {
	
	@Autowired
	private CarsRepository carsRepository;

	@Override
	public Cars saveDetails(Cars cars) {
		return carsRepository.save(cars);
	}

	@Override
	public List<Cars> showAll() {
		
		return carsRepository.findAll();
	}

	@Override
	public Cars pickByIdUpdate(Long id) {
		
		return carsRepository.findById(id).orElseThrow(()->
		new ResponseStatusException(HttpStatus.NOT_FOUND,"not found id :"+id));
	}

	@Override
	public Cars deleteById(Long id) {
		Cars car= pickByIdUpdate(id);
		carsRepository.delete(car);
		return car;
	}

	@Override
	public List<Cars> findByBrand(String brand) {
		return carsRepository.findByBrandIgnoreCase(brand);
	}

	@Override
	public List<Cars> findByName(String name) {
		return carsRepository.findByNameIgnoreCase(name);
	}

	@Override
	public List<Cars> findByYearAndGreater(Integer year, Cars cars) {
		return carsRepository.findByYearIsGreaterThanEqual(year, cars);
	}

}

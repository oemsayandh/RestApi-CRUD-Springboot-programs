package com.company.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.company.entity.Cars;
import com.company.service.CarsService;

@RestController
@RequestMapping("/car-details")
public class CarsController {
	
	@Autowired CarsService carsService;
	
	@PostMapping
	public Cars saveCarDetails(@RequestBody Cars cars) {
		return carsService.saveDetails(cars);
	}
	
	@GetMapping
	public List<Cars> showAllCarsDetails() {
		return carsService.showAll();
		
	}
	
	@GetMapping("/{id}")
	public Cars showDetailsById(@PathVariable long id) {
		return carsService.pickByIdUpdate(id);
		
	}
	
	@PutMapping("/{id}")
	public Cars ModifyById(@PathVariable Long id,@RequestBody Cars cars) {
		carsService.pickByIdUpdate(id);
		cars.setId(id);
		return carsService.saveDetails(cars);
		
	}
	
	@DeleteMapping("/{id}")
	public Cars deleteById(@PathVariable Long id) {
		return carsService.deleteById(id);
		
	}
	
	@GetMapping("/searchbrand/{brand}")
	public List<Cars> searchByBrand(@PathVariable String brand){
		return carsService.findByBrand(brand);
	}
	
	@GetMapping("/search/{name}")
	public List<Cars> searchByName(@PathVariable String name){
		return carsService.findByName(name);
	}
	
	@GetMapping("/searchyear/{year}")
	public List<Cars> searchByName(@PathVariable Integer year,@RequestBody Cars cars){
		return carsService.findByYearAndGreater(year, cars);
	}
	
	

}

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

import com.company.entity.Appoinmets;
import com.company.service.AppoinmnetService;

@RestController
@RequestMapping("/Appoinmets")
public class AppoinmetsController {
	
	@Autowired
	private AppoinmnetService appoinmnetService;
	
	@PostMapping
	public Appoinmets saveDetails(@RequestBody Appoinmets appoinmets) {
		return appoinmnetService.saveAllDetails(appoinmets);
	}
	
	@GetMapping
	public List<Appoinmets> showAllAppoinments(){
		return appoinmnetService.viewAllDetails();
	}
	
	@GetMapping("/{id}")
	public Appoinmets showAppoinmentById(@PathVariable Long id){
		return appoinmnetService.getbyId(id);
	}
	
	@PutMapping("/{id}")
	public Appoinmets modifyAppoinmets(@PathVariable Long id,@RequestBody Appoinmets appoinmets) {
		appoinmets.setId(id);
		return appoinmnetService.saveAllDetails(appoinmets);
	}
	
	@DeleteMapping("/{id}")
	public Appoinmets deleteAppoinments(@PathVariable Long id) {
		return appoinmnetService.deleteById(id);
	}
	
	
	

}

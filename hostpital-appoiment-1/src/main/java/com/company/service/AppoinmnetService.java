package com.company.service;

import java.util.List;

import com.company.entity.Appoinmets;

public interface AppoinmnetService {
	public Appoinmets saveAllDetails(Appoinmets appoinmnets);
	
	public List<Appoinmets> viewAllDetails();
	
	public Appoinmets getbyId(Long id);
	
	public Appoinmets deleteById(Long id);
	
	
	

}

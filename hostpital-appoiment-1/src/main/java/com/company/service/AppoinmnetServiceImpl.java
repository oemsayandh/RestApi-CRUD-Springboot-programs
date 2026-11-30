package com.company.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.company.entity.Appoinmets;
import com.company.repository.AppoinmnetRepository;

@Service
public class AppoinmnetServiceImpl implements AppoinmnetService{
	
	@Autowired
	private AppoinmnetRepository appoinmnetRepository;

	@Override
	public Appoinmets saveAllDetails(Appoinmets appoinmnets) {
		return appoinmnetRepository.save(appoinmnets);
	}

	@Override
	public List<Appoinmets> viewAllDetails() {
		return appoinmnetRepository.findAll();
	}

	@Override
	public Appoinmets getbyId(Long id) {
		
		return appoinmnetRepository.findById(id).orElseThrow(()-> 
		new ResponseStatusException(HttpStatus.NOT_FOUND,"id not found :"+id));
	}

	@Override
	public Appoinmets deleteById(Long id) {
		
		Appoinmets appoinmets = getbyId(id);
		appoinmnetRepository.delete(appoinmets);
		return appoinmets;
	}

}

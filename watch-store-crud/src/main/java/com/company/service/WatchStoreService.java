package com.company.service;

import java.util.List;

import com.company.entity.WatchStore;

public interface WatchStoreService {
	
	public WatchStore saveAllDetails(WatchStore watchStore);
	
	public List<WatchStore> viewAllDetails();
	
	public WatchStore pickByIdUpdate(Long id);
	
	public List<WatchStore> findByName(String brand);
	
	public WatchStore deleteById(Long id);
	
	
	

}

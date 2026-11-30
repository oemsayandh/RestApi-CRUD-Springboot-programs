package com.company.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.company.entity.WatchStore;
import com.company.repository.WatchStoreRepository;

@Service
public class WatchStoreServiceImpl implements WatchStoreService {
	
	@Autowired 
	private WatchStoreRepository watchStoreRepository;

	@Override
	public WatchStore saveAllDetails(WatchStore watchStore) {
		return watchStoreRepository.save(watchStore);
	}

	@Override
	public List<WatchStore> viewAllDetails() {
		
		return watchStoreRepository.findAll();
	}

	@Override
	public WatchStore pickByIdUpdate(Long id) {
		return watchStoreRepository.findById(id).orElseThrow(()->
		new ResponseStatusException(HttpStatus.NOT_FOUND,"id not found"+id));
	}


	@Override
	public WatchStore deleteById(Long id) {
		WatchStore watchStore = pickByIdUpdate(id);
		watchStoreRepository.delete(watchStore);
		return watchStore;
		
	}

	@Override
	public List<WatchStore> findByName(String brand) {
		return watchStoreRepository.findByBrand(brand);
	}

}

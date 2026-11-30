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

import com.company.entity.WatchStore;
import com.company.service.WatchStoreService;

@RestController
@RequestMapping("/watch-store")
public class WatchStoreController {
	
	@Autowired
	private WatchStoreService watchStoreService;
	
	@PostMapping
	public WatchStore saveAll(@RequestBody WatchStore watchStore) {
		return watchStoreService.saveAllDetails(watchStore);
		
	}
	
	@GetMapping
	public List<WatchStore> viewAll(){
		return watchStoreService.viewAllDetails();
	}
	
	@GetMapping("/search/{brand}")
	public List<WatchStore> searchByName(@PathVariable String brand){
		return watchStoreService.findByName(brand);
	}
	
	@GetMapping("/{id}")
	public WatchStore showById(@PathVariable Long id) {
		return watchStoreService.pickByIdUpdate(id);
	}
	
	@PutMapping("/{id}")
	public WatchStore modifyByid(@PathVariable Long id,@RequestBody WatchStore watchStore) {
		watchStoreService.pickByIdUpdate(id);
		watchStore.setId(id);
		return watchStoreService.saveAllDetails(watchStore);
		
	}
	
	@DeleteMapping("/{id}")
	public WatchStore deleteById(@PathVariable Long id,@RequestBody WatchStore watchStore) {
		watchStoreService.pickByIdUpdate(id);
		watchStore.setId(id);
		return watchStoreService.deleteById(id);
	}
	

}

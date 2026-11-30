package com.company.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.company.entity.WatchStore;


public interface WatchStoreRepository extends JpaRepository<WatchStore, Long> {
	
	public List<WatchStore>  findByBrand(String brand);

}

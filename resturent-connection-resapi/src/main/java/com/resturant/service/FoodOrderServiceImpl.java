package com.resturant.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.resturant.entity.FoodOrder;
import com.resturant.repository.FoodOrderRepository;

@Service
public class FoodOrderServiceImpl implements FoodOrderService {
	
	@Autowired
	FoodOrderRepository foodOrderRepository;

	@Override
	public FoodOrder fillCustomOrder(FoodOrder order) {
		
		return foodOrderRepository.save(order);
	}

	@Override
	public List<FoodOrder> showAllOrderableProducts() {
		
		return foodOrderRepository.findAll();
	}

	@Override
	public FoodOrder pickOrderProductById(Long orderId) {
		
		return foodOrderRepository.findById(orderId).orElseThrow(()-> new
		ResponseStatusException(HttpStatus.NOT_FOUND,"if is not valid"+orderId));
	}

}

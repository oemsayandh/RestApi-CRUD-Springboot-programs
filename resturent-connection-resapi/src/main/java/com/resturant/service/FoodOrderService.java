package com.resturant.service;

import java.util.List;

import com.resturant.entity.FoodOrder;

public interface FoodOrderService {
	FoodOrder fillCustomOrder(FoodOrder order);
	
	List<FoodOrder> showAllOrderableProducts();
	
	FoodOrder pickOrderProductById(Long orderId);

}

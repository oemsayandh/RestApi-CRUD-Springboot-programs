package com.resturant.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.resturant.entity.FoodOrder;
import com.resturant.service.FoodOrderService;

@RestController
@RequestMapping("/orders")
public class FoodOrderController {
	@Autowired
	private FoodOrderService foodOrderService;
	
	@GetMapping
	public List<FoodOrder> showProducts(){
		return foodOrderService.showAllOrderableProducts();
		
	}
	
	@GetMapping("/{orderId}")
	public FoodOrder selectOrderById(@PathVariable Long orderId) {
		return foodOrderService.pickOrderProductById(orderId);
		
	}
	
	@PostMapping
	public FoodOrder saveCustomOrder(@RequestBody FoodOrder foodOrder) {
		return foodOrderService.fillCustomOrder(foodOrder);
		
	}
	
	

}

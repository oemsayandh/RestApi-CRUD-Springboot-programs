package com.resturant.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resturant.entity.FoodOrder;

public interface FoodOrderRepository extends JpaRepository<FoodOrder, Long>{

}

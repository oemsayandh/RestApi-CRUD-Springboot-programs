package com.resturant.dto;

import java.sql.Date;

public class SalesDTO {
	
	private Long customerId;
	private String customerName;
	private Double price;
	private Date date;
	private Integer quantity;
	
	public SalesDTO(Long customerId, String customerName, Double price, Integer quantity, Date date) {
		this.customerId = customerId;
		this.customerName = customerName;
		this.price = price;
		this.quantity = quantity;
		this.date = date;
		
	}

	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public Long getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}

}

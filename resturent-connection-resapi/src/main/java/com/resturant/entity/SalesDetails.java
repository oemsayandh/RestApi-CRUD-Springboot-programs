package com.resturant.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="sales_details")
public class SalesDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="sales_id")
	private Long salesId;
	
	@Column(name="sales_date")
	private Date date;
	

	@ManyToOne
	@JoinColumn(name="order_id")
	private FoodOrder salesDetails;
	
	public SalesDetails() {
		
	}
	
	public Long getSalesId() {
		return salesId;
	}

	public void setSalesId(Long salesId) {
		this.salesId = salesId;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}


	public FoodOrder getSalesDetails() {
		return salesDetails;
	}

	public void setSalesDetails(FoodOrder salesDetails) {
		this.salesDetails = salesDetails;
	}


}

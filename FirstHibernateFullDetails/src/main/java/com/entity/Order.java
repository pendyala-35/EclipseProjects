package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="orders")
public class Order {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="name")
	private String orderName;
	@Column(name="quantity")
	private int quantuty;
	
	
	public Order() {
		super();
	}


	public Order(int id, String orderName, int quantuty) {
		super();
		this.id = id;
		this.orderName = orderName;
		this.quantuty = quantuty;
	}

	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getOrderName() {
		return orderName;
	}


	public void setOrderName(String orderName) {
		this.orderName = orderName;
	}


	public int getQuantuty() {
		return quantuty;
	}


	public void setQuantuty(int quantuty) {
		this.quantuty = quantuty;
	}


	@Override
	public String toString() {
		return "Order [id=" + id + ", orderName=" + orderName + ", quantuty=" + quantuty + "]";
	}
	
	
	

}

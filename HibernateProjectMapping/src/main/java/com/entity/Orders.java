package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Orders {

	
	@Id
	private int orderId;
	private String orderName;
	private int quantity;
	
	@ManyToOne
	@JoinColumn(name="person_id")
	private Person person;
	
	public Orders() {
		
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public String getOrderName() {
		return orderName;
	}

	public void setOrderName(String orderName) {
		this.orderName = orderName;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public Person getPerson() {
		return person;
	}

	public void setPerson(Person person) {
		this.person = person;
	}

	public Orders(int orderId, String orderName, int quantity) {
		super();
		this.orderId = orderId;
		this.orderName = orderName;
		this.quantity = quantity;
	
	}

	@Override
	public String toString() {
		return "Orders [orderId=" + orderId + ", orderName=" + orderName + ", quantity=" + quantity + "]";
	}
	
}

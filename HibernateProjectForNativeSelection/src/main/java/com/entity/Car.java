package com.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;

@Entity
public class Car {
	
	@EmbeddedId
	private CarId carId;
	private String name;
	private double price;
	
	public Car() {
		
	}

	public Car(CarId carId, String name, double price) {
		super();
		this.carId = carId;
		this.name = name;
		this.price = price;
	}

	public CarId getCarId() {
		return carId;
	}

	public void setCarId(CarId carId) {
		this.carId = carId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Car [carId=" + carId + ", name=" + name + ", price=" + price + "]";
	}
	

}

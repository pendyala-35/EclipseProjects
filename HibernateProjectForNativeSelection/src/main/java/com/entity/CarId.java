package com.entity;

import jakarta.persistence.Embeddable;

@Embeddable
public class CarId {
	
	private int id;
	private String engNumber;
	
	public CarId() {
		
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getEngNumber() {
		return engNumber;
	}

	public void setEngNumber(String engNumber) {
		this.engNumber = engNumber;
	}

	public CarId(int id, String engNumber) {
		super();
		this.id = id;
		this.engNumber = engNumber;
	}

	@Override
	public String toString() {
		return "CarId [id=" + id + ", engNumber=" + engNumber + "]";
	}
	

}

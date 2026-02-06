package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
//If the table name and class name is not similar we will use @table here
//@Table(name="car")
public class Car {
	@Id
	//If the id id auto generated we will use generationid
	//@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	//if the column name and field name is different we will use @column
	//@Column(name="cost")
	private int cost;
	
	public Car() {
		
	
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getCost() {
		return cost;
	}

	public void setCost(int cost) {
		this.cost = cost;
	}

	public Car(int id, String name, int cost) {
		super();
		this.id = id;
		this.name = name;
		this.cost = cost;
	}

	@Override
	public String toString() {
		return "Car [id=" + id + ", name=" + name + ", cost=" + cost + "]";
	}
	

}

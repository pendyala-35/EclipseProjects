package com.dependency;

public class Person {
	
	private int personID;
	private String name;
	private Address address;
	
	public Person() {
		
	}
	public int getPersonID() {
		return personID;
	}
	public void setPersonID(int personID) {
		this.personID = personID;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	public Person(int personID, String name, Address address) {
		super();
		this.personID = personID;
		this.name = name;
		this.address = address;
	}
	@Override
	public String toString() {
		return "Person [personID=" + personID + ", name=" + name + ", address=" + address + "]";
	}
	
	

}

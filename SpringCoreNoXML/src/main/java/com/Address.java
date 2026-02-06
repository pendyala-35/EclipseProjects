package com;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Address {
	@Value("${pincode}")
	private int pincode;
	@Value("${street}")
	private String street;
	
	public Address() {
		
	}

	public int getPincode() {
		return pincode;
	}

	public void setPincode(int pincode) {
		this.pincode = pincode;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public Address(int pincode, String street) {
		super();
		this.pincode = pincode;
		this.street = street;
	}

	@Override
	public String toString() {
		return "Address [pincode=" + pincode + ", street=" + street + "]";
	}
	

}

package com.inheritace;

public class FuelCar extends Car {
	
	int fuelCapacity=40;
	
	public FuelCar(int fuel) {
    super();
		System.out.println("This is the non-parameterized constructor");
		System.out.println("If we create an object it will automatically calls this constructor");
	}
	
	
	
	void fueling(int fuel) {
		System.out.println("We can able to fill the fuel to the car.....");
	}

}

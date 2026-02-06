package com;

import java.util.Arrays;

public class Test {
	public static void main(String[] args) {
		
		//Object creation for Driver class with parameterized constructor 
		Driver driver1=new Driver("Car","Mohan", 1, 2435);
		Driver driver2=new Driver("Lorry", "Kalki",2, 3454);
		Driver driver3=new Driver("Car", "Narendra",3, 4600);
		Driver driver4=new Driver("Auto", "Sairam",4, 6546);
		Driver driver5=new Driver("Auto", "Ravi",5, 3200);
		
		//Drivers Array with driver objects
		Driver[] drivers= {driver1, driver2, driver3, driver4, driver5};
		
		//inputs for methods 
		String category="Lorry";
		int driverId=2;
		
		//Travel class object creation
		Travel travel=new Travel();
		
		//isCarDriver method calling
		boolean isCarDriver=travel.isCarDriver(driver3);
		System.out.println("The given driver is belongs to Car category :"+isCarDriver);
		
		
		//retrivebyDriverId method calling
		String driverDetails=travel.retrivebyDriverId(drivers, driverId);
		System.out.println(driverDetails);
		
		
		//retriveCountOfDrivers method calling
		int count=travel.retrivrCountOfDrivers(drivers, category);
		System.out.println("Total number of drivers available for given "+category+" category :"+count);
		
		
		
		//retriveDriver method calling
		Driver[] driverByCategory=travel.retriveDriver(drivers, category);
		System.out.println(Arrays.toString(driverByCategory));
		
		
		//retrivrMaximumDistanceTravelledDriver
		System.out.println(travel.retriveMaximumDistanceTravelledDriver(drivers));
	}

}

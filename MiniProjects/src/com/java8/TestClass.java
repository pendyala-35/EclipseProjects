package com.java8;

import java.util.ArrayList;
import java.util.List;

public class TestClass {
	public static void main(String[] args) {
		
		
		DriverClass driverClass1=new DriverClass(1,"Mohan","car",10000);
		DriverClass driverClass2=new DriverClass(6,"Ravi","Lorry",5524.55);
		DriverClass driverClass3=new DriverClass(3,"Ramu","Bike",5462.22);
		DriverClass driverClass4=new DriverClass(5,"Pranith","Scotty",4572.5);
		DriverClass driverClass5=new DriverClass(7,"Satish","Car",8546.57);
		DriverClass driverClass6=new DriverClass(4,"Venu","Lorry",7458);
		DriverClass driverClass7=new DriverClass(2,"Kalki","Auto",9642.513);
		
		
		List<DriverClass> driverList=new ArrayList<>();
		driverList.add(driverClass1);
		driverList.add(driverClass2);
		driverList.add(driverClass3);
		driverList.add(driverClass4);
		driverList.add(driverClass5);
		driverList.add(driverClass6);
		driverList.add(driverClass7);
		
		
		
		TravelClass travelClass=new TravelClass();
		System.out.println(travelClass.isCarDriver(driverClass1));
		
		
		System.out.println(travelClass.retriveByDriverID(driverList, 15));
		
		System.out.println(travelClass.retriveCountOfDrivers(driverList, "Lorry"));
		
		System.out.println(travelClass.retriveDriver(driverList, "Lorry"));
		
		System.out.println(travelClass.retriveMaximumDistanceTravelledDriver(driverList));
		
	}

}

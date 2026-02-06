package com.java8;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TravelClass { 
	
	public boolean isCarDriver(DriverClass driver) {
		return (driver.getDriverCategory().equalsIgnoreCase("Car"));
	}
	
	public String retriveByDriverID(List<DriverClass> driverList, int driverId) {
	
		
	for(DriverClass drivers:driverList) {
		if(drivers.getDriverId()==driverId) 
		{
			return "Driver name is "+ drivers.getDriverName() +" belonging to the category "+ drivers.getDriverCategory() +" traveled "+drivers.totalDistance +" KM so far";  
		}
	    }
	return "No Driver found";
	        }
	
	public  int retriveCountOfDrivers(List<DriverClass> driverlist, String driverCategory) {
		int count=0;
		for(DriverClass drivers:driverlist) {
			if(drivers.getDriverCategory().equalsIgnoreCase(driverCategory)) {
				count++;
			}
		}
		return count;
	}
	
	public List<DriverClass> retriveDriver(List<DriverClass> driverList, String driverCategory){
		
		List<DriverClass> sorted= driverList.stream().filter(d-> d.getDriverCategory().equalsIgnoreCase(driverCategory)).toList();
		
		return sorted;
	}
	
	public DriverClass retriveMaximumDistanceTravelledDriver(List<DriverClass> driverList){
		return driverList.stream().sorted((e1,e2)-> Double.compare(e2
				
				.getTotalDistance(), e1.getTotalDistance())).findFirst().get();
	}

}

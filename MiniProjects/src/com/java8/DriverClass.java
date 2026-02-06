package com.java8;

public class DriverClass {
	
	int driverId;
	String driverName;
	String driverCategory;
	double totalDistance;
	
	public DriverClass() {
		
	}
    public DriverClass(int driverId, String driverName,String driverCategory,double totalDistance) {
    	this.driverId=driverId;
    	this.driverName=driverName;
    	this.driverCategory=driverCategory;
    	this.totalDistance=totalDistance;
    }
    public void setDriverId(int driverId) {
    	this.driverId=driverId;
    }
    public int getDriverId() {
    	return driverId;
    }
    public void setDriverName(String driverName) {
    	this.driverName=driverName;
    }
    public String getDriverName() {
    	return driverName;
    }
    public void setDriverCategory(String driverCategory) {
    	this.driverCategory=driverCategory;
    }
    public String getDriverCategory() {
		return driverCategory;
	}
    public void setTotalDistance(double totalDistance) {
    	this.totalDistance=totalDistance;
    }
    public Double  getTotalDistance() {
    	return totalDistance;
		
	}
    
    @Override
    public String toString() {
    	
    	return "Driver[DriverId="+driverId+", DriverName="+driverName+", DriverCategory="+driverCategory+", TotalDistance="+totalDistance+" ]";
    }
	
}

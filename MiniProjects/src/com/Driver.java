package com;

public class Driver {
	
	private String categotry;
	
	private int driverId;
	
	private String driverName;
	
	private double totalDistance;
	
	public Driver()
	{
		
	}
	public Driver(String category, String driverName,int driverId, double totalDistance) {
		this.driverId=driverId;
		this.driverName=driverName;
		this.totalDistance=totalDistance;
		this.categotry=category;
	}
	
	public int getDriverId() {
		return driverId;
	}
	public void setDriverId(int driverId) {
		this.driverId = driverId;
	}
	public String getDriverName() {
		return driverName;
	}
	public void setDriverName(String driverName) {
		this.driverName = driverName;
	}
	public double getTotalDistance() {
		return totalDistance;
	}
	public void setTotalDistance(double totalDistance) {
		this.totalDistance = totalDistance;
	}
	
	public String getCategotry() {
		return categotry;
	}
	public void setCategotry(String categotry) {
		this.categotry = categotry;
	}
	@Override
	public String toString() {
		return "Driver [categotry=" + categotry + ", driverId=" + driverId + ", driverName=" + driverName
				+ ", totalDistance=" + totalDistance + "]";
	}
	
	
	
   
}

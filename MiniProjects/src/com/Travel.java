package com;

public class Travel {
	
	
	//This is travel class first method checking the given driver belongs to Car category or not
	public boolean isCarDriver(Driver driver) {
		boolean value = false;
		String category="Car";
		if(driver.getCategotry().equals(category)) {
			value=true;
		}
		return value;
	}
	
	
	//This is retriveByDriverId method, which provide all driver details with driver id
	public String retrivebyDriverId(Driver driver[], int driverId) {
		   String driverDetails=null;
		  for(int i=0;i<driver.length;i++) {
			  if(driver[i].getDriverId()==driverId) {
				  driverDetails=("Driver name is "+driver[i].getDriverName() +" Belonging to the category "+driver[i].getCategotry() +" traveled "+
						 driver[i].getTotalDistance()+" KM so far");   
			  }
		  }
		  return driverDetails;
		
	}
	
	
	//This is retriveCountOfDriver method, which provides the total count of drivers in given category
	public int retrivrCountOfDrivers(Driver[] driver,String category) {
           int count=0;
           for(int i=0;i<driver.length;i++) {
        	   if(driver[i].getCategotry().equals(category)) {
        		   count++;
        	   }
           }
           return count;
	}
	
	
	//This is retriveDriver method, which provides complete data of drivers belongs to given category
	public Driver[] retriveDriver(Driver[] driver, String Category) {
		int length=0;
		for(int i=0;i<driver.length;i++) {
			if(driver[i].getCategotry().equals(Category)) {
				length++;
			}
		}
		Driver[] drivers=new Driver[length];
		int j=0;
		for(int i=0;i<driver.length;i++) {
			if(driver[i].getCategotry().equals(Category)) {
				drivers[j]=driver[i];
				j++;
			}
		}
		return drivers;
	}
	
	
	
	
	//This is retriveMaximumDistanceTravelledDriver, which provides complete details of driver who drive maximum distance among the given list
     public Driver retriveMaximumDistanceTravelledDriver(Driver[] driver) {
    	 double maximumDistance=0;
    	 Driver drivers=null;
    	 for(int i=0;i<driver.length;i++) {
    		 if(driver[i].getTotalDistance()>maximumDistance) {
    			 maximumDistance=driver[i].getTotalDistance();
    		 }
    	 }
    	 
    	 for(int i=0;i<driver.length;i++) {
    		 if(driver[i].getTotalDistance()== maximumDistance) {
    			 drivers=driver[i];
    		 }
    	 }
    	 return drivers;
     }
}
































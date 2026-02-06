package com.lambda;

public class Test {
	
	public static void main(String[] args) {
		
		
		//normal way
		Vehicle vehicle=new Vehicle();
		vehicle.start();
		
		
	      //Anonymous inner class
		LambdaTest lorry=new Vehicle()
				{
			   @Override
			public void start() {
				System.out.println("Started lorry");
			}
			
				};
				lorry.start();
				
	   //Lambda expression			
				LambdaTest bike=()-> System.out.println("Start the Bike");
				
				bike.start();
	}

}

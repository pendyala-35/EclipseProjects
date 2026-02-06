package com.anonymous;

public class Test {
	
	public static void main(String[] args) {
		
		Bike bike=new Bike();
		
		bike.start();
		bike.driver();
		
		
		//Anonymous Inner class
		Anonymusclass lorry=new Bike()
				{
			
			public void start()
			{
				System.out.println("Lorry is started");
				}
			
			public void stop() {
				System.out.println("Lorry is stopped");
			}
			public void driver()
			{
				System.out.println("Driver from Lorry");
			}
			};
			
			lorry.start();
			lorry.driver();
			//here even if this one created in anonymous class also we can't access because it is not there in Parent class
		  //  lorry.stop();
	}	
			

}

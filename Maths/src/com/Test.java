package com;

import java.util.Random;

public class Test {
	
	public static void main(String[] args) {
		
		
		//here it is Absolute method prints positive numbers
		System.out.println(Math.abs(-10));
		
		// This is max value in both given
		System.out.println(Math.max(100, 90));
		
		// This is min value in both given
		System.out.println(Math.min(100, 90));
		
		//Round will convert the decimal to nearest possible integer
		System.out.println(Math.round(6.8));
		
		//ceil is the method it will goes to next value
		System.out.println(Math.ceil(3.3));
		
		//Floor will print the before value
		System.out.println(Math.floor(3.8));
		
		//Power will give power of the value
		System.out.println(Math.pow(2, 3));
		
		//sqrt will give square root value
		System.out.println(Math.sqrt(25));
		
		
		//we have a cube root as well
		System.out.println(Math.cbrt(8));
		
		//random method will through 0.0 to 1.0 values
		System.out.println(Math.random());
		System.out.println(Math.random()*100);
		
		Random r=new Random();
		System.out.println(r.nextInt(1000));
	}

}

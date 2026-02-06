package com;

public interface Interface3 {
	
	public void sayHi();
	
	public void sayBye();
	
	
	//This is the default method introduced in java-8
	default int defaultMethod() {
		return 5;
	}
	
	//Here I am overriding the default method which is given in interface3
	public default void defaultMethod1()
	{
		System.out.println("This is a parent default method");
	}
	
	
	//If you declare a method as static we can't override
	static void staticMethod() {
		System.out.println("This is static method from interface");
	}
	
	static String staticMethod2() {
		return "Mohan";
	}
}

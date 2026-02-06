package com;

public class Impl implements Interface3{
	
	public void sayHi()
	{
		System.out.println("HI...");
	}
	public void sayBye()
	{
		System.out.println("Bye...");
	}
	
	@Override
	 public void defaultMethod1() {
		System.out.println("This is a child default method");
	}
}

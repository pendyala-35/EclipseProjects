package com.inheritace;

class A{
	public A() {
		System.out.println("This is Parent non para A");
	}
	public A(int n) {
		System.out.println("This is Parent para A");
	}
	
}

class B extends A{
	public B() {
		super();
		System.out.println("This is Child non-para B");
	}
	public B(int n) {
		super(10);
		System.out.println("This is child para B");
	}
	
}
	

public class SuperUsage {
	
	public static void main(String[] args) {
		B obj=new B(10);
		
	}

}

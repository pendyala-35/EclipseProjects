package com;

public class Blocks {

	int a;
	static {
		System.out.println("This is block before main method");
		int b=10;
		//a=20;
	}
	
	public static void main(String[] args) {
		
		System.out.println("This is main block");
		Blocks b=new Blocks();
	}
	static {
		System.out.println("This is static block 1");
	}
	public Blocks() {
		System.out.println("Ths is a constructor class");
	}
	{
		System.out.println("This is instance block");
		
	}

}

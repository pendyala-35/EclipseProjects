package com;

public class MyThread2 extends Thread{
	  
	@Override
	public void run() {
     //Here we can set a name for thread but it will not reflect in JVM
		Thread.currentThread().setName("This is MyThread2");
		String name=Thread.currentThread().getName();
		System.out.println(name);
		
		for(int i=1;i<=10;i++) {
		System.out.println("Thread2...");
	}
	}
	
	 
}



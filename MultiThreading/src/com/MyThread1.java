package com;

public class MyThread1 extends Thread {
	
	@Override
	public void run() {
		
     //Here we can set a name for thread but it will not reflect in JVM
		Thread.currentThread().setName("This is MyThread1");
		String name=Thread.currentThread().getName();
		System.out.println(name);
		
		
	for(int i=1;i<=10;i++) {
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Thread1....");
	}
	}

}

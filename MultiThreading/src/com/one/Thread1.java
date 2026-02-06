package com.one;

public class Thread1 extends Thread {
	
	@Override
	public void run() {
		
		for(int i=1;i<=1000;i++) {
			Thread.currentThread().setPriority(10);
			System.out.println("This is thread1");
		}
	}
	
	

}

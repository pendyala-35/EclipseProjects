package com.one;

public class Thread2 implements Runnable{
	
	@Override
	public void run() {
		Thread.currentThread().setPriority(1);
		for(int i=0;i<100;i++) {
			System.out.println("This is thread2");
		}
		
	}

}

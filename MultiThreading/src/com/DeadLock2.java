package com;

public class DeadLock2 extends Thread{
	DeadLock d1;
	
	
	@Override
	public void run() {
		try {
			//dead lock condition
			d1.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Print from Dead lock 2");
		
	}

}

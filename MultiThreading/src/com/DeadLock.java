package com;

public class DeadLock extends Thread {
	
	DeadLock2 d2;
	
	
	@Override
	public void run() {
		
		try {
			//dead lock condition
			d2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Print from Dead Lock");
	}

}

package com;

public class WaitAndNotify {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		System.out.println(Thread.currentThread().getPriority());
		Thread5 t5=new Thread5();//New stage
		t5.start();//Runnable stage
		//t5.join();//Blocked/waiting stage
		synchronized (t5) {
			t5.wait();
			System.out.println(t5.count);//Running stage
		}
		System.out.println("Hello");
		
		
	}
	
	
}

class Thread5 extends Thread{
	
	
	int count=0;
	
	@Override
	public  void run() {
		Thread.currentThread().setPriority(8);//setting the priority 
		System.out.println(Thread.currentThread().getPriority());//Getting the priority
		synchronized (this) {
			for(int i=0;i<10;i++) {
				count++;
			}
			this.notify();
		}
		System.out.println("Mohan");
		
	}
	
	
}

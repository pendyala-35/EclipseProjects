package com;

//In a single class we can create multiple classes but only one class will be public class and that should be the declared class(Means same file name)
public class MainThread {

	public static void main(String[] args) throws InterruptedException {
	    Counter counter=new Counter();
	    
	    
		Thread1 thread1=new Thread1(counter);
		Thread2 thread2=new Thread2(counter);
		
		thread1.start();
		thread2.start();
		
	    thread1.join();
	    thread2.join();
		
		
		//Here we are using sleep for main method to hold for 2 sec
//	  try {
//		Thread.sleep(2000);
//	} catch (InterruptedException e) {
//		// TODO Auto-generated catch block
//		e.printStackTrace();
//	}	
		
		
      System.out.println("Count value :"+counter.count);
		
	}

}

class Thread1 extends Thread {
	
Counter counter;
	
	public Thread1(Counter counter) {
		this.counter=counter;
	}
	@Override
	public void run() {

		for (int i = 1; i <= 1000; i++) {
         
          counter.increment();
		}
	}

}

class Thread2 extends Thread {
	Counter counter;
	
	public Thread2(Counter counter) {
		this.counter=counter;
	}
	
	@Override
	public void run() {
		for (int i = 1; i <= 1000; i++) {
			counter.increment();
		}
	}
}

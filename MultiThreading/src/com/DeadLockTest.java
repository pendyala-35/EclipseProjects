package com;

public class DeadLockTest {

	public static void main(String[] args) {

		DeadLock d1 = new DeadLock();
		DeadLock2 d2 = new DeadLock2();
		
		d1.d2=d2;
		d2.d1=d1; 

		d1.start();
		d2.start();
System.out.println("Hi");
	}
}

package com;

public class Test {

	public static void main(String[] args) {
		String name=Thread.currentThread().getName();
		System.out.println(name);
		
		
		MyThread1 myThread1=new MyThread1();
		MyThread2 myThread2=new MyThread2();
		
		//This is different for runnable
		//Here the parent reference variable holding the child object
		Runnable myThread3=new MyThread3();
		Thread t3=new Thread(myThread3);
		
		myThread1.start();
		myThread2.start();
		t3.start();
		
		
		sayBye();
//		sayHi();
	}
	
	static void sayBye() {
		for(int i=0;i<=5;i++) {
			System.out.println("Bye..");
		}
	}
	static void sayHi()
{
		for(int i=0;i<5;i++) {
			System.out.println("Hii..");}
		}
}

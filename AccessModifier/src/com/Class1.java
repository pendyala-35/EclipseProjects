package com;


public class Class1 {
	
	public int num=10;
	private int num1=25;
	protected int num2=50;
	int num3=100;
	
	public void hi()  {
		System.out.println("Hi....");
	}
	private void bye() {
		System.out.println("Bye......");
	}
	protected void hello() {
		System.out.println("Hello......");
	}
	void welcome() {
		System.out.println("Welcome....");
	}
	public Class1() {
		System.out.println("This is constructor");
	}
	
	
	public static void main(String[] args) {
		Class1 c=new Class1();
		System.out.println(c.num);
		c.hi();
		System.out.println(c.num1);
		c.bye();
		System.out.println(c.num2);
		c.hello();
		System.out.println(c.num3);
		c.welcome();
		
	}

}

package com;
public class Class2 {
	
	public static void main(String[] args) {
		Class1 c=new Class1();
		System.out.println("From class2 :"+c.num);
		c.hi();
		System.out.println(c.num2);
		c.hello();
		System.out.println(c.num3);
		c.welcome();
	//	System.out.println(c.num1);// Gives an error because of private
		
	}

}

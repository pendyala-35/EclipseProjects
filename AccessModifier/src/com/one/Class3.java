package com.one;
import com.Class1;
public class Class3 {
	
	public static void main(String[] args) {
		Class1 c=new Class1();
		Class3 c1=new Class3();
		System.out.println("From class 3 :"+c.num);
		c.hi();
		//These are not useful here because of protected.
		//System.out.println(c1.num2);
		//c1.hello();
	}

}

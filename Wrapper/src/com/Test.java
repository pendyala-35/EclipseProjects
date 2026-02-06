package com;

public class Test {
public static void main(String[] args) {
	int a=10;
	
	Integer b=new Integer(10);
	
	System.out.println(a);
	System.out.println(b);
	
	Integer c= Integer.valueOf(a);//till java-5 verson
	Integer e=a;//Autoboxing
	
	int d=b.intValue();//un-boxing
	int f=b;
	
	String num="2000";
	int num2=Integer.parseInt(num);// it is used to convert the string to number
	
	String num3=String.valueOf(f);
	
	System.out.println(num2+f);
	
}
}

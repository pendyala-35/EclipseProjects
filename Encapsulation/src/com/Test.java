package com;

public class Test {

	
	public static void main(String[] args) {
		User u=new User();
		
		System.out.println(u.age=20);
		System.out.println(u.name="Mohan");
		
		u.setAge1(40);
		u.setAge1(233);
		u.setName1("Helloooo");
		
		
		System.out.println(u.getAge1());
		System.out.println(u.getName1());
	}
}

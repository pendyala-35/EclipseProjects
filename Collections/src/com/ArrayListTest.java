package com;

import java.util.ArrayList;

public class ArrayListTest {
	
	public static void main(String[] args) {
		
		ArrayList li=new ArrayList<>();
		li.add("Mohan");
		li.add(10);
		li.add(4.5);
		System.out.println(li);
		System.out.println(li.size());
		System.out.println(li.get(2));
		li.add(new Employee("Kalki", 19));
		li.add(1,"Mohan");
		System.out.println(li);
		
		ArrayList a2=new ArrayList<>();
		System.out.println(a2.isEmpty());
		System.out.println(li.contains("Mohan"));
		System.out.println(li.indexOf("Mohan"));
		System.out.println(li.lastIndexOf("Mohan"));
//		li.clear();
//        System.out.println(li);
//        System.out.println(li.isEmpty());
//        System.out.println(li.size());
		a2.addAll(li);
		System.out.println(a2);
	}
}

class Employee{
	String name;
	
	int num;

	public Employee(String name, int num) {
		super();
		this.name = name;
		this.num = num;
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", num=" + num + "]";
	}
	
	
}

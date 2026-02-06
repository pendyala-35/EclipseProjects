package com;

public class Test {
	
	public static void main(String[] args) throws CloneNotSupportedException {
		
		
		Employee employee=new Employee(1,"Mohan");
		
		System.out.println(employee);
		
		Employee emp=(Employee) employee.clone();
		System.out.println(emp);
		
		employee.name="Kalki";
		System.out.println(employee);
		
		//shallow copy
		System.out.println(emp);
	}

}

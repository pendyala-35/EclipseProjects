package com;

import java.util.Objects;

public class Person {

	int age;
	int age1 = 20; // it is called as declaration with initialization
	String name;
	
	public Person() {
		
	}
	
	public Person(int age, String name) {
		this.age=age;
		this.name=name;
	}
	
	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
	}
	@Override
	public boolean equals(Object obj) {
		Person person=(Person) obj;
		System.out.println(this.age);
		return (this.age==person.age&& this.name.equals(person.name));
	}
	 @Override
	public int hashCode() {
		
		return Objects.hash(this.age, this.name);
	}

	public static void main(String[] args) {
		
		Person person=new Person();
		person.age=22;
		person.name="Mohan";
		System.out.println(person.age);
		System.out.println(person.name);
		
		
		Person person2=new Person(10, "Mohan");
		System.out.println(person2.age);
		System.out.println(person2.name);
		
		Person person3=new Person();
		person3.setAge(10);
		person3.setName("Mohan");
		System.out.println(person3.getAge());
		System.out.println(person3.getName());
		
		boolean isSame = person.equals(person2);
		System.out.println(isSame);
		
		boolean isSame2 = person2.equals(person3);
		System.out.println(isSame2);
		
		System.out.println(person.hashCode());
		System.out.println(person2.hashCode());
		System.out.println(person3.hashCode());
		
	  
		

	}
	

}

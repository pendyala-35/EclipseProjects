package com;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class HashSetOperation {
	public static void main(String[] args) {
		
		Set<Students> student=new HashSet<>();
		Students s1=new Students(1,"Mohan");
		Students s2=new Students(2,"Kalki");
		Students s3=new Students(2,"Kalki");
		
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println(s3.hashCode());
		
		//hasSet will consider hash code for comparison
		//TreeSet can't be able to sort the custom class
		//Tree Set does not allow null values as input 
		student.add(s1);
		student.add(s2);
		student.add(s3);
		
		System.out.println(student);
		
		//we need override the equals and hashcode for removing duplicates
	}

}

class Students{
	
	int id;
	String name;
	
	public Students()
            {
		}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Students(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	

	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Students other = (Students) obj;
		return id == other.id && Objects.equals(name, other.name);
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + "]";
	}
	
}

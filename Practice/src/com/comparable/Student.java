package com.comparable;

public class Student implements Comparable<Student>{
	
	int id;
	String name;
	
	public Student() {
		
	}
	public Student(int aId,String aName) {
		super();
		this.id=aId;
		this.name=aName;
	}
	
	public void setId(int id) {
		this.id=id;
	}
	public void setName(String name) {
		this.name=name;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	
	
	@Override
	public String toString() {
		return "Student[id="+id+" name= "+name+" ]";
	}
	
	//Here I am over riding the compare to method for sort the student using id
//	@Override
//	public int compareTo(Student student) {
//		
//		return Integer.compare(this.id, student.id);
//	}
	
	@Override
	public int compareTo(Student o) {
		
		return this.name.compareTo(o.name);
	}

}

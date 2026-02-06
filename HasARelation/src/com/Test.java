package com;

public class Test {

	public static void main(String[] args) {
		

		Professor p=new Professor();
		p.setExperience(10);
		p.setName("Mohan");
		p.setSubject("Java");
		
		Department d=new Department();
		d.setName("Malli");
		d.setCountOfStudents(100);
		d.setProfessor(p);
		
		Department d1=new Department();
		d1.setCountOfStudents(90);
		d1.setName("Sai");		
		d1.setProfessor(new Professor("Mohan2","Java2",20));
		
		Department d3=new Department("Raju",30, new Professor("Mohan3","Java3",30));
		
		
		System.out.println(d);
		System.out.println(d1);
		System.out.println(d3);
	}
	

}

package com.comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentTest {
public static void main(String[] args) {
	
	List<Student> students=new ArrayList<>();
	students.add(new Student(101,"Mohan"));
	students.add(new Student(106,"Kalki"));
	students.add(new Student(104,"Uday"));
	students.add(new Student(103,"Vimal"));
	students.add(new Student(102,"Suresh"));
	students.add(new Student(105,"Ramesh"));
	
	System.out.println(students);
	Collections.sort(students);
	System.out.println("This is the output after implemeting the functional interface comparable");
	System.out.println(students);
}
}

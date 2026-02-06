package com.comparable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

public class Test {
	
	public static void main(String[] args) {
		
//Student
		List<Student> student=new ArrayList<Student>();
		
		student.add(new Student(12,"Mohan"));
		student.add(new Student(3,"Raju"));
		student.add(new Student(32,"Janu"));
		student.add(new Student(16,"Pavan"));
		
		
		//If we try to print it is printing in insertion order
		System.out.println(student);
		
		
		//Generally for printing the elements in order we use sort
		//but it doesn't work with custom classes
		//Collections.sort(student);
		//Hence I am implementing the comparable interface for student now i can be able to sort
		Collections.sort(student);
		System.out.println(student);
		System.out.println("-----------------------------------------------------");
		
		
//Employee
//		List<Employee> employees=new ArrayList<>();
//		employees.add(new Employee(1,"Python","Mohan"));
//		employees.add(new Employee(4,"Ruby","Hari"));
//		employees.add(new Employee(3,"C","Uday"));
//		employees.add(new Employee(2,"Java","Narendra"));
//		
//		
//		//I am commenting this because I am writing a lambda expression of ID comparator
//		System.out.println(employees);
//		Collections.sort(employees, new IdComparator());
//		System.out.println(employees);
//		System.out.println("-----------------------------------------------------");
//		
//		System.out.println(employees);
//		Collections.sort(employees, new NameComparator());
//		System.out.println(employees);
//		
//		System.out.println("-----------------------------------------------------");
//		
//		//Here it self we can create a Anonymous inner class as well
//		Comparator<Employee> comparatorEmployee=new Comparator<Employee>() {
//
//			@Override
//			public int compare(Employee emp1, Employee emp2) {
//				return emp1.domain.compareTo(emp2.domain);
//			}
//		};
//		
//		Collections.sort(employees, comparatorEmployee );
//		System.out.println(employees);
//		
//		Comparator<Employee> idComparator=(Employee e1, Employee e2)->{return Integer.compare(e1.empId, e2.empId);};
//		Collections.sort(employees, idComparator);
//		System.out.println(employees);
//		
//		Collections.sort(employees, (m1, m2)-> m1.domain.compareTo(m2.domain));
//		System.out.println(employees);
		
		
		
		TreeSet<Employee> empset=new TreeSet<>(new IdComparator());
		empset.add(new Employee(1,"Python","Mohan"));
		empset.add(new Employee(4,"Ruby","Hari"));
		empset.add(new Employee(2,"C","Uday"));
		empset.add(new Employee(2,"Java","Narendra"));
		
		System.out.println(empset);
	}

}

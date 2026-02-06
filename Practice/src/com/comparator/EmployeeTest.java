package com.comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class EmployeeTest {
	  public static void main(String[] args) {
		
		  List<Employee> employees=new ArrayList<>();
		  employees.add(new Employee(1,"sai", 20000));
		  employees.add(new Employee(5,"Ram", 45000));
		  employees.add(new Employee(2,"Raj", 38000));
		  employees.add(new Employee(3,"Jye", 54000));
		  employees.add(new Employee(4,"Sri", 23090));
		  
		  System.out.println(employees);
//Type-Comparator		  
		  Collections.sort(employees, new IdComparator());
		  System.out.println(employees);
		  
//Type-2-comparator		  
		  Comparator<Employee> nameComparator=new Comparator<Employee>() {
			  @Override
			public int compare(Employee o1, Employee o2) {
				
				return o1.getEmpName().compareTo(o2.getEmpName());
			}
		};
		Collections.sort(employees, nameComparator);
		System.out.println(employees);
		
//Type-3-comparator		
		Comparator<Employee> nameComparator2=(e1,e2)->{return e1.getEmpName().compareTo(e2.getEmpName());};
		Collections.sort(employees, nameComparator2);
		System.out.println(employees);
		
//Type-4-comparator
		Collections.sort(employees, (e1,e2)-> Integer.compare(e2.getEmpSalary(), e1.getEmpSalary()));
		System.out.println(employees);
	}

}

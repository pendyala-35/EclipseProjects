package com.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Test {
	
	public static void main(String[] args) {
		
		List<Integer>  nums=new ArrayList<>(Arrays.asList(2,43,5,64,2,3));
		
		nums.forEach((num)->System.out.println(num));
		
		List<Integer> even=nums
		.stream()
		.filter((n)->n%2==0)//Intermediate
		.collect(Collectors.toList());//Terminal
		
		System.out.println(even);
		
		
		List<Employee> employees=new ArrayList<>();
		employees.add(new Employee(101,"Mohan",2000));
		employees.add(new Employee(101,"Mohan",1000000));
		employees.add(new Employee(101,"Mohan",64533));
		employees.add(new Employee(101,"Mohan",44444));
		
		List<Employee> higherSalary=employees
		.stream()
		.filter((emp)->emp.salary>100000)
		.toList();
		System.out.println(higherSalary);
		//for sorting
		List<Employee> sorted=employees
		.stream()
		.sorted((e1,e2)->Integer.compare(e1.salary, e2.salary)).toList();
		
		
		System.out.println(sorted);
		
		employees.stream().map((emp)->emp.salary+5000).forEach(emp-> System.out.println(emp));
		List<Employee> salaries=employees.stream().map((emp)->new Employee(emp.empId,emp.empName,emp.salary+5000)).toList();
		System.out.println(salaries);
		
		
		//duplicate
		System.out.println(nums);
		List<Integer> unique=nums.stream().distinct().toList();
		System.out.println(unique);
		
		//highest value
		Integer high=nums.stream().sorted(Comparator.reverseOrder()).findFirst().get();
		System.out.println(high);
		
		Integer secondHighest=nums.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		System.out.println(secondHighest);
}
	
}

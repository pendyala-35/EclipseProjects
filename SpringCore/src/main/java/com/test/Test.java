package com.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.Employee;
import com.Student;

public class Test {
	public static void main(String[] args) {
		
		
		ApplicationContext container=new ClassPathXmlApplicationContext("beans.xml");
        //StudentBean(container);
		Employee employee = container.getBean("emp",Employee.class);
		System.out.println(employee);
        
	}

	private static void StudentBean(ApplicationContext container) {
		Student student = container.getBean("student", Student.class);
        Student student2 = container.getBean("student2", Student.class);
        System.out.println(student);
        System.out.println(student2);
        System.out.println(student==student2);
	}

}

package com.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.dependency.Person;

public class PersonAndAddessTest {
	
	public static void main(String[] args) {
		
		ApplicationContext container=new ClassPathXmlApplicationContext("beans.xml");
		Person person = container.getBean("person", Person.class);
		System.out.println(person);
	}

}

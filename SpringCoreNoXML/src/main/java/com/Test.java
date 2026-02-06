package com;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.primary.SimTest;

public class Test {
	
	public static void main(String[] args) {
		
		ApplicationContext container=new AnnotationConfigApplicationContext(Config.class);
//		Person person = container.getBean("person",Person.class);
//		System.out.println(person);
		
		SimTest simTest = container.getBean("simTest",SimTest.class);
		simTest.callSim();
		
	}

}

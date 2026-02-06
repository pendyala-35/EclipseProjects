package com.application;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.entity.Employees;

public class Application {
	public static void main(String[] args) {
		
		Configuration configuration=new Configuration();
		configuration.configure("hibernate.cfg.xml");
		configuration.addAnnotatedClass(Employees.class);
		
		SessionFactory factory=configuration.buildSessionFactory();
		Session session=factory.openSession();
		
		Employees emp=new Employees(4,"john@gamil.com",50000);
		session.beginTransaction();
		session.persist(emp);
		session.getTransaction().commit();
		System.out.println("Inserted");
		
	}

}

package com.utility;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.entity.Car;
import com.entity.Student;

public class HibernateUtility {
	
	private static SessionFactory sessionFactory=null;
	
	public static SessionFactory getSessionFactory() {
		if(sessionFactory==null) {
			Configuration cfg=new Configuration();
			cfg.configure("hibernate.cfg.xml");
			cfg.addAnnotatedClass(Student.class);
			cfg.addAnnotatedClass(Car.class);
			
			SessionFactory sessionFactory=cfg.buildSessionFactory();
			return sessionFactory;
		}
		return sessionFactory;
	}

}

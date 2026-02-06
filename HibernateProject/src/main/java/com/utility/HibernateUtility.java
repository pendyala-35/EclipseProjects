package com.utility;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.entity.Car;

public class HibernateUtility {
	
	private static SessionFactory factory=null;
	
	public static SessionFactory getSessionFactory() {
		if(factory==null) {
			Configuration cfg=new Configuration();
			cfg.configure("hibernate.cfg.xml");
			cfg.addAnnotatedClass(Car.class);
			
			factory=cfg.buildSessionFactory();
			return factory;
		}
		return factory;
		
	}

}

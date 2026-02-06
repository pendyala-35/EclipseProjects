package com.util;


import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.entity.Order;

public class UtilClass {
	
	private static SessionFactory factory=null;
	
	public static SessionFactory getSessionFactory() {
		if(factory==null) {
		Configuration cfg=new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(Order.class);
		factory=cfg.buildSessionFactory();
		
		return factory;
		}
		return factory;
	}
	
		

}

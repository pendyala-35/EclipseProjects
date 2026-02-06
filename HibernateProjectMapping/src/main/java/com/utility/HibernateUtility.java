package com.utility;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.entity.Course;
import com.entity.Orders;
import com.entity.Passport;
import com.entity.Person;
import com.entity.Trainee;
import com.entity.User;

public class HibernateUtility {
	
	private static SessionFactory sessionFactory=null;
	
	public static SessionFactory getSessionFactory()
	{
		if(sessionFactory==null) {
			Configuration cfg=new Configuration();
			cfg.configure("hibernate.cfg.xml");
			cfg.addAnnotatedClass(User.class);
			cfg.addAnnotatedClass(Passport.class);
			cfg.addAnnotatedClass(Person.class);
			cfg.addAnnotatedClass(Orders.class);
			cfg.addAnnotatedClass(Trainee.class);
			cfg.addAnnotatedClass(Course.class);
			
			SessionFactory sessionFactory=cfg.buildSessionFactory();
			return sessionFactory;
		}
		return sessionFactory;
		
	}
}

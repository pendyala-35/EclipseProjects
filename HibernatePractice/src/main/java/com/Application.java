package com;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.entity.Car;

public class Application {
	public static void main(String[] args) {
		
		
		Configuration configuration=new Configuration();
		configuration.configure("hibernate.cfg.xml");
		configuration.addAnnotatedClasses(Car.class);
		
		
		SessionFactory factory=configuration.buildSessionFactory();
		Session session=factory.openSession();
		Car car=new Car(5,"Benz",50000);
		session.beginTransaction();
	    session.persist(car);
		session.getTransaction().commit();


	}

}

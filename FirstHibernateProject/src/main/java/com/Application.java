package com;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.entity.Orders;

public class Application {

public static void main(String[] args) {
	
	Configuration configuration=new Configuration();
	configuration.configure("hibernate.cfg.xml");
	configuration.addAnnotatedClass(Orders.class);
	
	SessionFactory factory=configuration.buildSessionFactory();
	Session session=factory.openSession();
	
	Orders orders=new Orders(5,"Latha",9);
	session.beginTransaction();
	session.persist(orders);
	session.getTransaction().commit();
	
	System.out.println("Data inserted successfully");
	
	
	
}
}

package com.application;


import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.entity.Order;
import com.util.UtilClass;

public class Application {
	
	public static void main(String[] args) {
	      deleteData();
		
	}
	public static void insertData() {
		SessionFactory factory=UtilClass.getSessionFactory();
		Session session=factory.openSession();
		
		Order order=new Order(9,"Srinu",12);
		session.beginTransaction();
		session.persist(order);
		session.getTransaction().commit();
		
		System.out.println("Inserted successfully");
	}
	public static void getData() {
		SessionFactory factory=UtilClass.getSessionFactory();
		Session session=factory.openSession();
		
		Order order=session.find(Order.class, 1);
		System.out.println(order);
	}
	public static void updateData() {
	   SessionFactory sessionFactory = UtilClass.getSessionFactory();
	   Session session = sessionFactory.openSession();
	   
	   Order order=session.find(Order.class, 5);
	   order.setQuantuty(50);
	   
	   session.beginTransaction();
	   session.merge(order);
	   session.getTransaction().commit();
	}
	public static void deleteData() {
		  SessionFactory sessionFactory = UtilClass.getSessionFactory();
		  Session session = sessionFactory.openSession();
		  Order order=new Order(9,"",0);
		  
		  session.beginTransaction();
		  session.remove(order);
		  session.getTransaction().commit();
	}

}

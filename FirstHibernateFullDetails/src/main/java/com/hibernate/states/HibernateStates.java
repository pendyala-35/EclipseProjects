package com.hibernate.states;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.entity.Order;
import com.util.UtilClass;

public class HibernateStates {
	
	public static void main(String[] args) {
		
		SessionFactory sessionFactory = UtilClass.getSessionFactory();
		Session session = sessionFactory.openSession();
		// This is Transient state
		//Here the object is not associated with any session
		Order order=new Order(10,"Jahnavi",5);// This is Transient state
		
		session.beginTransaction();
		//Here the object is associated with session
		session.persist(order);//This is in persistent state
		session.getTransaction().commit();
		session.close();
		
		
		//here the resource session is already closed hence it comes as detached state
		order.setQuantuty(5);// This is detached state
	}

}

package com.states;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import com.entity.Car;
import com.utility.HibernateUtility;

public class ObjectStates {
	
      //we have total 3 object states in Hibernate
	  // 1. Transient
	  // 2. Persistent
	  // 3. Detached
	
	public static void main(String[] args) {
		
		SessionFactory sessionFactory = HibernateUtility.getSessionFactory();
		Session session = sessionFactory.openSession();
		
		Car car=new Car(8,"Nissan",300000);//This is transient state
		
		session.beginTransaction();
		session.persist(car);//this is persistent state
		
		session.getTransaction().commit();
		
		session.clear();//detached state
		car.setCost(3000000);
	}

}

package com.embedded;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.entity.Car;
import com.entity.CarId;
import com.utility.HibernateUtility;

public class EmbeddedApplication {
	
	public static void main(String[] args) {
		
		       SessionFactory sessionFactory = HibernateUtility.getSessionFactory();
		       Session session = sessionFactory.openSession();
		       
		       embeddedInsertion(session);
		       embeddedUpdate(session);
		        embeddedSelection(session);
		       EmbeddedDelete(session);
		       
	}

	private static void EmbeddedDelete(Session session) {
		session.beginTransaction();
		 Car car = session.find(Car.class, new CarId(2,"S123"));
		 session.remove(car);
		 session.getTransaction().commit();
		 session.close();
	}

	private static void embeddedSelection(Session session) {
		Car car = session.find(Car.class,new CarId(1,"H123"));
		   System.out.println(car);
	}

	private static void embeddedUpdate(Session session) {
		session.beginTransaction();
		   Car car = session.find(Car.class,new CarId(1,"H123"));
		   car.setPrice(2000000);
		   System.out.println(car);
		   session.getTransaction().commit();
		   session.close();
	}

	private static void embeddedInsertion(Session session) {
		session.beginTransaction();
		   Car car=new Car(new CarId(2,"S123"),"Suzuki",800000);
		   session.persist(car);
		   session.getTransaction().commit();
		   session.close();
	}

}

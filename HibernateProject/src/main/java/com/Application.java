package com;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.entity.Car;
import com.utility.HibernateUtility;

public class Application {
	
	public static void main(String[] args) {
		//insertData();
		//selectData();
		//updataData();
		deleteData();

		
	}
	
	public static void insertData() {
		SessionFactory sf=HibernateUtility.getSessionFactory();
		Session session = sf.openSession();
		
		Car car=new Car(7,"Mahindra",100000);
		
		session.beginTransaction();
		session.persist(car);
		session.getTransaction().commit();
		
	}
	public static void selectData() {
		SessionFactory sf=HibernateUtility.getSessionFactory();
		Session session = sf.openSession();
		
		Car car = session.find(Car.class, 5);
		System.out.println(car);
	}
	public static void updataData() {
		SessionFactory sessionFactory = HibernateUtility.getSessionFactory();
		Session session=sessionFactory.openSession();
		
		Car car = session.find(Car.class, 5);
		car.setCost(5000000);
		
		session.beginTransaction();
		session.merge(car);
		session.getTransaction().commit();
	}
	public static void deleteData() {
		SessionFactory sessionFactory = HibernateUtility.getSessionFactory();
		Session session = sessionFactory.openSession();
		
		Car car=new Car(7,"",0);
		
		session.beginTransaction();
		session.remove(car);
		session.getTransaction().commit();
		
	}

}








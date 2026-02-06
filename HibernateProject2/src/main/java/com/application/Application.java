package com.application;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.entiy.Student;
import com.utility.HibernateUtility;

public class Application {
	public static void main(String[] args) {
		
		SessionFactory sessionFactory = HibernateUtility.getSessionFactory();
		Session session = sessionFactory.openSession();
		
		Student student=new Student("Fayaz",79);
		Student student1=new Student("Mohan",98);
		
		session.beginTransaction();
		session.persist(student);
		session.persist(student1);
		session.getTransaction().commit();
		
		session.close();
	}

}

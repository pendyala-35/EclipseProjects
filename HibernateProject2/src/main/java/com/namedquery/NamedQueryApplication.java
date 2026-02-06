package com.namedquery;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import com.entiy.Student;
import com.utility.HibernateUtility;

public class NamedQueryApplication {
	
	public static void main(String[] args) {
		
		SessionFactory sessionFactory = HibernateUtility.getSessionFactory();
		Session session = sessionFactory.openSession();
		
		        selectNamedQuery(session);
		        //updateNamedQuery(session);
		        //insertNamedQuery(session);
		
		          
	}

	private static void insertNamedQuery(Session session) {
		session.beginTransaction();
		MutationQuery query = session.createNamedMutationQuery("insertStudents");
		query.setParameter(1, "Bhagya");
		query.setParameter(2, 88);
		query.executeUpdate();
		session.getTransaction().commit();
		session.close();
	}

	private static void updateNamedQuery(Session session) {
		session.beginTransaction();
		MutationQuery query = session.createNamedMutationQuery("updateStudents");
		query.setParameter(1, "Bhavani P");
		query.setParameter(2, 4);
		query.executeUpdate();
		session.getTransaction().commit();
	}

	private static void selectNamedQuery(Session session) {
		Query<Student> query = session.createNamedQuery("allStudents",Student.class);
		List<Student> list = query.list();
		System.out.println(list);
	}

}

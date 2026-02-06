package com.application;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.NativeQuery;

import com.entity.Student;
import com.utility.HibernateUtility;

public class Application {
	
	public static void main(String[] args) {
		
//		selectUisngNative();
//		insertUsingNative();
//		UpdateUsingNative();
		
		deleteUsingNative();
		
		
		
		
		
	}

	private static void deleteUsingNative() {
		SessionFactory sessionFactory=HibernateUtility.getSessionFactory();
		Session session = sessionFactory.openSession();
		
		session.beginTransaction();
		MutationQuery query = session.createNativeMutationQuery("delete from student where studentId=?1 and name=?2");
		query.setParameter(1, 5);
		query.setParameter(2, "Bhavani");
		query.executeUpdate();
		session.getTransaction().commit();
		session.close();
	}

	private static void UpdateUsingNative() {
		SessionFactory sessionFactory=HibernateUtility.getSessionFactory();
		Session session = sessionFactory.openSession();
		
		session.beginTransaction();
		MutationQuery query = session.createNativeMutationQuery("update student set marks=?1 where name=?2");
		query.setParameter(1, 100);
		query.setParameter(2, "Mohan");
		query.executeUpdate();
		session.getTransaction().commit();
		session.close();
	}

	private static void insertUsingNative() {
		SessionFactory sessionFactory=HibernateUtility.getSessionFactory();
		Session session = sessionFactory.openSession();
		
		session.beginTransaction();
		MutationQuery query = session.createNativeMutationQuery("insert into student (name, marks)values(?1, ?2)");
		query.setParameter(1,"Bhavani");
		query.setParameter(2, 78);
		query.executeUpdate();
		session.getTransaction().commit();
		session.close();
	}

	private static void selectUisngNative() {
		SessionFactory sessionFactory=HibernateUtility.getSessionFactory();
		Session session = sessionFactory.openSession();
		
		NativeQuery<Student> query = session.createNativeQuery("select * from Student", Student.class);
		List<Student> list = query.list();
		System.out.println(list);
	}
	
	

}

package com.hql;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.SelectionQuery;

import com.entiy.Student;
import com.utility.HibernateUtility;

public class HQLClass {

	public static void main(String[] args) {
		
		SessionFactory sessionFactory = HibernateUtility.getSessionFactory();
		Session session = sessionFactory.openSession();
		
     	//select(session);
	    //selectWhere(session);
		//insert(session);
		//update(session);
		
		extracted(session);
		
		
	}
	private static void extracted(Session session) {
		session.beginTransaction();
		MutationQuery query = session.createMutationQuery("delete from Student where studentId=?1");
		query.setParameter(1, 3);
		query.executeUpdate();
		session.getTransaction().commit();
		session.close();
	}
	//This method is used for DML operation update
	private static void update(Session session) {
		session.beginTransaction();
		MutationQuery query = session.createMutationQuery("update Student set marks=?1 where studentId=?2");
		query.setParameter(1, 99);
		query.setParameter(2, 1);
		query.executeUpdate();
		session.getTransaction().commit();
		session.close();
	}

     //This method is used for DML operation insert
	private static void insert(Session session) {
		session.beginTransaction();
		MutationQuery query = session.createMutationQuery("insert into Student (name, marks) values (?1,?2)");
		query.setParameter(1,"Kalki");
		query.setParameter(2, 67);
		query.executeUpdate();
		session.getTransaction().commit();
		session.close();
	}

	
	//This method is used for DQL operation select
	private static void selectWhere(Session session) {
		SelectionQuery<Student> query = session.createSelectionQuery("from Student where marks=?1", Student.class);
		query.setParameter(1, 79);
		List<Student> list = query.list();
		System.out.println(list);
	}
	//This method is used for DQL operation select
	private static void select(Session session) {
		SelectionQuery<Student> query = session.createSelectionQuery("from Student", Student.class);
		List<Student> list = query.list();
		System.out.println(list);
	}
}

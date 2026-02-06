package com.mapping;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.entity.Passport;
import com.entity.User;
import com.utility.HibernateUtility;

public class OnetoOneMapping {
	
	public static void main(String[] args) {
		
		SessionFactory sessionFactory = HibernateUtility.getSessionFactory();
		Session session = sessionFactory.openSession();
		
		//insertUsingOnetoOnemapping(session);
		
		//selectUsingOnetoOneMapping(session);
		
		//deleteUsingOnetoOneMapping(session);
		
		selectUsingPassport(session);
	}

	private static void selectUsingPassport(Session session) {
		Passport passport = session.find(Passport.class, 1003);
		System.out.println(passport.getUser());
	}

	private static void deleteUsingOnetoOneMapping(Session session) {
		session.beginTransaction();
		session.remove(new User(2,"",new Passport(1001,"")));
		session.getTransaction().commit();
		session.close();
	}

	private static void selectUsingOnetoOneMapping(Session session) {
		User user = session.find(User.class, 1);
		System.out.println(user);
	}

	private static void insertUsingOnetoOnemapping(Session session) {
		User user=new User("Janu",new Passport(1003,"Vizag"));
		session.beginTransaction();
		session.persist(user);
		session.getTransaction().commit();
		session.close();
	}

}

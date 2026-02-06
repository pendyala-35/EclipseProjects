package com.mapping;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.entity.Orders;
import com.entity.Person;
import com.utility.HibernateUtility;

public class OneToManyMapping {
	
	public static void main(String[] args) {
		
		SessionFactory sessionFactory = HibernateUtility.getSessionFactory();
		Session session = sessionFactory.openSession();
		
		//insert(session);
		//select(session);
		//update(session);
		
		session.beginTransaction();
		Orders orders = session.find(Orders.class, 2);
		session.remove(orders);
		session.getTransaction().commit();
		session.close();
		
		
		
		
	}

	private static void update(Session session) {
		session.beginTransaction();
		Person person = session.find(Person.class, 1);
		person.setName("Fayaz");
		List<Orders> orders = person.getOrders();
		Orders orders2 = orders.get(0);
		orders2.setOrderName("Refrigirator");
		session.merge(person);
		session.getTransaction().commit();
		session.close();
	}

	private static void select(Session session) {
		Person person = session.find(Person.class, 1);
		System.out.println(person);
		System.out.println(person.getOrders());
	}

	private static void insert(Session session) {
		Person person=new Person("Mohan","9652346598");
		Orders order=new Orders(1,"Fridge",1);
		Orders order2=new Orders(2,"AC",1);
		order.setPerson(person);
		order2.setPerson(person);
		
		List<Orders> orders=new ArrayList<Orders>();
		orders.add(order);
		orders.add(order2);
		
		person.setOrders(orders);
		
		session.beginTransaction();
		session.persist(person);
		session.getTransaction().commit();
		session.close();
	}

}

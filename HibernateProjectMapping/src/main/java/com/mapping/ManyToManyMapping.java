package com.mapping;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.entity.Course;
import com.entity.Trainee;
import com.utility.HibernateUtility;

public class ManyToManyMapping {
	
	public static void main(String[] args) {
		
		SessionFactory sessionFactory = HibernateUtility.getSessionFactory();
		Session session = sessionFactory.openSession();
		
		session.beginTransaction();
		
		List<Trainee> trainees1=new ArrayList<Trainee>();
		List<Trainee> trainees2=new ArrayList<Trainee>();
		List<Course> courses1=new ArrayList<Course>();
		List<Course> courses2=new ArrayList<Course>();
		
		Trainee t1=new Trainee("Mohan");
		Trainee t2=new Trainee("Kalpana");
		Trainee t3=new Trainee("Jagan");
		
		trainees1.add(t1);
		trainees1.add(t2);
		
		trainees2.add(t3);
		
		Course c1=new Course(1,"Java");
		Course c2=new Course(2,"Python");
		Course c3=new Course(3,"AI");
		
		courses1.add(c1);
		courses1.add(c2);
		
		courses2.add(c3);
		
		t1.setCourses(courses1);
		t2.setCourses(courses1);
		t3.setCourses(courses2);
		
		c1.setTrainees(trainees1);
		c2.setTrainees(trainees1);
		c3.setTrainees(trainees2);
		
		session.beginTransaction();
		session.persist(t1);
		session.persist(t2);
		session.persist(t3);
		session.getTransaction().commit();

		
		
	}

}

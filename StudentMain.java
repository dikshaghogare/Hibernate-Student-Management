package com.hibernate.practice;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class StudentMain {

	public static void main(String[] args) {
		
		Configuration configuration=new Configuration();
		configuration.configure("hibernate.cfg.xml");
		
		SessionFactory sessionFactory=configuration.buildSessionFactory();
		Session session=sessionFactory.openSession();
		
		Student student=new Student();
		student.setStudName("diksha");
		student.setStudAge(23);
		student.setStudCity("pune");
		student.setStudCourse("BCA");
	
		Transaction transaction=session.beginTransaction();
		session.save(student);
		transaction.commit();
		session.close();
		sessionFactory.close();
		System.out.println("Student Saved Successfully...!");
	}

}

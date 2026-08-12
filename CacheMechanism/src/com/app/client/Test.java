package com.app.client;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.app.conf.Hibernateutil;
import com.app.model.Student;

public class Test {

	public static void main(String[] args) {

		Session session1=Hibernateutil.getSessionFactory().openSession(); 
		Student s1 = session1.get(Student.class, 1); 
		System.out.println(s1);
//		session1.clear();
		session1.evict(s1);
		Student s2 = session1.get(Student.class, 1);
		System.out.println(s2);

	    
		Session session2=Hibernateutil.getSessionFactory().openSession(); 
		Student s3 = session2.get(Student.class, 2);
		System.out.println(s3);
//	    session2.clear();
		session2.evict(s3);
		Student s4= session2.get(Student.class, 2);	
	    System.out.println(s4);
	}
}
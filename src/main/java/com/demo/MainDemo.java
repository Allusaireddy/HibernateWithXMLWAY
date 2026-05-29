package com.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainDemo {
	
	public static void main(String[] args) {
		
		SessionFactory factory = new Configuration().configure().buildSessionFactory();
		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();
		
		Student st=new Student("ramu",38,"kdd");
		//save(), update(),delete(),get()--->session
		
		//session.save(st);// object is inserted inside a database
		
/* fetching a record based on the id */
		Student stu = session.get(Student.class, 3);
		
/* updating the obj based on given id */		
// 		stu.setStadd("america");
// 		stu.setStmarks(99);
// 		session.update(stu);
		
/* deleting the record based on the object */
		
//		session.delete(stu); //delete 3rd record from the database
		
 		System.out.println(stu);
		tx.commit();
	}

}

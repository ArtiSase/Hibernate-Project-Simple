package com.config;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Employee;
import com.entity.Student;

public class HibernateConfig {
	
	public static void main(String[] args) {
		
		//1.create object of Configuration Class.
		Configuration cfg=new Configuration();
		
		//2.call configure method.
		cfg.configure();  //it will read hibernate.cfg.xml file.
		
		//3.call buildSessionfactory method.
		SessionFactory sf=cfg.buildSessionFactory();   //to perform database operation. insert , update , delete,get
		
		
		Session ss=sf.openSession();  //we have different methods to perform CRUD operations.
		
		
		//we need to start the transaction to insert , update and delete data.
		Transaction tr=ss.beginTransaction();
		Student s1=new Student();
		s1.setId(5);
		s1.setName("sakshi");
		s1.setMarks(45.30);
//		
//		Employee e=new Employee();
//		e.setId(1);
//		e.setName("Vaishnavi");
//		e.setSalary(500000);
//		e.setGender("female");
//		e.setDep("IT");
//		
		ss.save(s1);   //to save the data in table ... save method is old thats why line is on.
		
		tr.commit(); //to save the data.
		
		ss.close();  // for the security
		
		//System.out.println("table created");
		
		
		
	}

}

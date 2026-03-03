package com.klu.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.klu.entity.Lecturers;

public class LecturersApp {
	public static void main(String[]args) {
		Configuration config=new Configuration().configure();
		SessionFactory sf=config.buildSessionFactory();
		Session s=sf.openSession();
		//create a record in db
//		Lecturers l=new Lecturers("ram","biology",30000);
//		s.persist(l);
//		Transaction txn=s.beginTransaction();
//	    txn.commit();
//		s.close();
	
		//retrive the record
//		s=sf.openSession();
//		Lecturers l=s.find(Lecturers.class,1);
//		System.out.println(l);
//		s.close();
//		//update the record in the db
//		s=sf.openSession();
//		Lecturers ls=s.find(Lecturers.class,1);
//		ls.setLname("naresh");
//		ls.setLsub("physics");
//		
//		s.merge(ls);
//		txn=s.beginTransaction();
//		txn.commit();
//		s.close();
		//delete the record in the db
//		s=sf.openSession();
//		Lecturers ld=s.find(Lecturers.class,1);
//		s.remove(ld);
//		txn=s.beginTransaction();
//		txn.commit();
//		s.close();
//		sf.close();
		String si="from Lecturers";
		Query<Lecturers> q=s.createQuery(si,Lecturers.class);
		List<Lecturers> list=q.getResultList();
		list.forEach(l->System.out.println(l));  
		
		
	}

}

package com.klu.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.klu.entity.Lecturers;

import jakarta.persistence.Tuple;


public class LecturersHQLApp {

	public static void main(String[] args) {
		Configuration config=new Configuration().configure();
		SessionFactory sf=config.buildSessionFactory();
		Session s=sf.openSession();
		
		//retriving all records with partial coloumns
		String hql1="select Lname,Lsub,Lsal from Lecturers";
		Query<Tuple> q=s.createQuery(hql1,Tuple.class);
		List<Tuple> list=q.getResultList();
		list.forEach(l-> System.out.println(l.get(0)+ "\t" +l.get(1)+ "\t" +l.get(2)));
		s.close();
		//named and positional parameters
		//retriving all the records with all coloumns using where clause
		String hql2="from Lecturers where Lsal>=:salary";
		s=sf.openSession();
		Query<Lecturers> q1=s.createQuery(hql2,Lecturers.class);
		q1.setParameter("salary",50000);
		List<Lecturers> list1=q1.getResultList();
		list.forEach(l->System.out.println(l));
		
		
		
		

	}

}

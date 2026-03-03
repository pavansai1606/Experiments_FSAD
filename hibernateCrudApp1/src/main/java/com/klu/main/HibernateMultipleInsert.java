package com.klu.main;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.klu.entity.Product;

public class HibernateMultipleInsert {
	public static void main(String[]args) {
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		Session s=sf.openSession();
		Transaction tx=s.beginTransaction();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of records to be inserted");
		int n=sc.nextInt();
		while(n>0) {
			
			String name=sc.next();
			double cost=sc.nextDouble();
			Product p=new Product(name,cost);
			s.persist(p);
			n--;
		}
		tx.commit();
		s.close();
		
		
	}

}

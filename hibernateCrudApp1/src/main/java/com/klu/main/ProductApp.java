package com.klu.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.klu.entity.Product;


public class ProductApp {
	public static void main(String[]args) {
		//step-1: getting configuration objrct
		Configuration config= new Configuration().configure("hibernate.cfg.xml");
		//step-2:getting session factory objrct
		SessionFactory sf=config.buildSessionFactory();
		//step-3:getting session object to connect direect to the DB
		Session s=sf.openSession();
		//creating a record in the DB
//		Product p=new Product("mangoes",4000);
//		s.persist(p);
//		Transaction txn=s.beginTransaction();
//		txn.commit();
//		s.close();
	String hql="from Product";
	Query<Product> q=s.createQuery(hql,Product.class);
	List<Product> list=q.getResultList();
	System.out.println(" using for each loop");
	for(Product p:list) {
		System.out.println(p);//this will work when you write the toString() method in entity class
	}
	System.out.println(" using the lambda for each");
	list.forEach(p->System.out.println(p));//same condn applied
	
		
	}

}

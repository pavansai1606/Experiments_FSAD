package com.klu.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

public class ProductUpdateApp {
	public static void main(String[]args) {
		Configuration config=new Configuration().configure();
		SessionFactory sf=config.buildSessionFactory();
		Session s=sf.openSession();
		Transaction tx=s.beginTransaction();
		
		//updating the values having the same values
//		String s1="update Product set pcost=pcost+500 where pcost=:cost";
//		MutationQuery update = s.createMutationQuery(s1);
//		update.setParameter("cost",1500);
//		int n = update.executeUpdate();
//		tx.commit();
//		if(n>0)
//		System.out.println("Number of records updated: "+n);
//		else
//			System.out.println("No records updated");
//		s.close();
		String s2="delete Product where pcost=?1";
		MutationQuery delete = s.createMutationQuery(s2);
		delete.setParameter(1,2000);
		int n = delete.executeUpdate();
		tx.commit();
		if(n>0) {
			System.out.println("No of records deleted: "+n);
		}else System.out.println("No records deleted");
		s.close();
		sf.close();
		
	}

}

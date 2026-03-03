package com.klu.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.klu.entity.Product;

import jakarta.persistence.Tuple;

public class ProductHQLApp {
	public static void main(String[]args) {
		Configuration config=new Configuration().configure();
		SessionFactory sf=config.buildSessionFactory();
		Session s=sf.openSession();
		
		//retriving all the records using hql
		String s1="from Product";
		Query<Product> q=s.createQuery(s1,Product.class);
		List<Product> list=q.getResultList();
		list.forEach(p->System.out.println(p));
		s.close();
		//retrivig all the records with speific  coloumn
		String s2="select pname,pcost from Product";
		s=sf.openSession();
		Query<Tuple> q1=s.createQuery(s2,Tuple.class);
		List<Tuple> list1=q1.getResultList();
		list1.forEach(p1->System.out.println(p1.get(0)+"\t"+p1.get(1)));
		s.close();
		//retriving the records by using the where clause
		String s3="from Product where pcost>=:cost";
		s=sf.openSession();
		Query<Product> q3=s.createQuery(s3,Product.class);
		q3.setParameter("cost",1000);
		List<Product> list2=q3.getResultList();
		list2.forEach(p->System.out.println(p));
		s.close();
		//HQLUSING THE POSITIONAL PARAMETERS
    	String s4="from Product where pcost>?1 and pcost<?2";
		s=sf.openSession();
		Query<Product> q4=s.createQuery(s4,Product.class);
		q4.setParameter(1,1000);
		q4.setParameter(2, 4000);
		List<Product>list4=q4.getResultList();
		list4.forEach(p->System.out.println(p));
		s.close();
		//retrining all the records with all columns in descending order
		String s5="from Product order by pcost DESC";
		s=sf.openSession();
		Query<Product> q5=s.createQuery(s5,Product.class);
		List<Product> list5=q5.getResultList();
		list5.forEach(p->System.out.println(p));
		s.close();
		//using aggregate functions
		/*
		 * we have different typrs of aggregate functions
		 * 1.COUNT
		 * 2.SUM
		 * 3.AVG
		 * 4.MIN
		 * 5.MAX
		 */
		String s6="select count(*) from Product";
		String s7="select sum(pcost) from Product";
		String s8="select avg(pcost) from Product";
		String s9="select min(pcost) from Product";
		String s10="select max(pcost) from Product";
		s=sf.openSession();
		Query<Long> q6=s.createQuery(s6,long.class);
		Long r1=q6.getSingleResult();
		System.out.println("Number of records : "+r1);
		Query<Double> q7=s.createQuery(s7,Double.class);
		Double r2=q7.getSingleResult();
		System.out.println("Sum of cost : "+r2);
		Query<Double> q8=s.createQuery(s8,Double.class);
		Double r3=q8.getSingleResult();
		System.out.println("Avg of cost : "+r3);
		Query<Double> q9=s.createQuery(s9,Double.class);
		Double r4=q9.getSingleResult();
		System.out.println("MIN of cost : "+r4);
		Query<Double> q10=s.createQuery(s10,Double.class);
		Double r5=q10.getSingleResult();
		System.out.println("MAX of cost : "+r5);
		s.close();
		//Pagination
		String s11="from Product";
		s=sf.openSession();
		Query<Product> q11=s.createQuery(s11,Product.class);
		q11.setFirstResult(0);
		q11.setMaxResults(2);
		List<Product> list11 = q11.getResultList();
		list11.forEach(p->System.out.println(p));
	
		
	}

}

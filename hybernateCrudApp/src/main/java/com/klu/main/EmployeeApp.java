package com.klu.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.klu.entity.Employee;

public class EmployeeApp {
	public static void main(String[] args) {
		//step-1:etting configuration object
		Configuration config = new Configuration().configure("hibernate.cfg.xml");
		//step2:getting session factory object
		SessionFactory sf = config.buildSessionFactory();
		//step-3:getting session object(single connection to db)
		Session s = sf.openSession();
		// create a record in the DB
//		 Employee e = new Employee(1005, "Kiranmai", "kiranmai@gmail.com"); //Transient state
//		    s.persist(e); //persistent state
		    //to store your data into db permanently, Transaction is required
		    Transaction tx = s.beginTransaction();
//		    tx.commit();
//		    s.close();
		//retrieve
		    s = sf.openSession();
		    //if you are using hibernate5 version, better to use either load() or get()
		    //if your are using hibernate6 onwards, better to use find() method
		    Employee employee = s.find(Employee.class, 1005);
		    System.out.println(employee);
		    s.close();
		//update
		    /*
		     * note: before updation, we must find the specific record from db
		     */
		    s = sf.openSession();
		    Employee emp1 = s.find(Employee.class, 1005);
		    //call setters to update specific fields
		    emp1.setName("Rajani Kanth");
		    emp1.setEmail("rajanikanth@gmail.com");
		    //update emp1 in session
		    s.merge(emp1); //from hibernate6 onwards
		    //to update this permanently in db, we must have transaction object
		    tx = s.beginTransaction();
		    tx.commit();
		    s.close();
		    
		//delete
		    /*
		     * note: before deletion, we must find the specific record from db
		     */
		    s = sf.openSession();
		    Employee emp2 = s.find(Employee.class, 1005);
		    //first remove the object from session
		    s.remove(emp2);
		    //remove it permanently from db using transaction object
		    tx = s.beginTransaction();
		    tx.commit();
		    s.close();
		    
		    sf.close();
	}
}

package com.klu.beans;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;

public class Student {
	private int sid;
	private String sname;
	private String email;
	//non-prmitive
	private Address address;
	
	public void setSid(int x) {
		this.sid=x;
		}
	public void setSname(String s) {
		this.sname=s;
	}
	public void setEmail(String e) {
		this.email=e;
	}
	
	@Autowired
	public void setAddress(Address a) {
		this.address=a;
	}
	public void getStudentDetails() {
		System.out.println("Student ID: "+sid);
		System.out.println("Student name: "+sname);
		System.out.println("Email: "+email);
		address.getAddress();
	}

}

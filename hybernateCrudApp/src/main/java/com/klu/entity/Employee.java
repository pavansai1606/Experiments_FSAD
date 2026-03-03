package com.klu.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "emp")
public class Employee {
	@Id
	private int id;
	private String ename;
	private String email;
	
	public Employee() {
		//default constructor
	}
	public Employee(int id,String name,String email) {
		super();
		this.id=id;
		this.ename=name;
		this.email=email;
	}
	//setters and getters for Id
	public void setId(int id) {
		this.id=id;
	}
	public int getId() {
		return this.id;
	}
	//getters and setters for name
	public void setName(String name) {
		this.ename=name;
	}
	public String getName() {
		return this.ename;
	}
	//setters and getters for email
	public void setEmail(String email) {
		this.email=email;
	}
	public String getEmail() {
		return this.email;
	}
	
	public String toString() {
		return "Employee[ id:"+id+" ,ename: "+ename+" ,email: "+email+"]";
	}
	

}

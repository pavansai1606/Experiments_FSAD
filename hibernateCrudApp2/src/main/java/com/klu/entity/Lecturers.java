package com.klu.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Lecturers {
	@Id
	@Column(name="id",nullable=false)
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int Lid;
	@Column(name="name",nullable=false,length=100)
	private String Lname;
	@Column(name="Subject",nullable=false)
	private String Lsub;
	@Column(name="salary",nullable=false)
	private int Lsal;
	public Lecturers() {
		
	}
	public Lecturers( String lname, String lsub,int sal) {
		super();
		Lname = lname;
		Lsub = lsub;
		Lsal=sal;
	}
	public int getLsal() {
		return Lsal;
	}
	public void setLsal(int lsal) {
		Lsal = lsal;
	}
	public int getLid() {
		return Lid;
	}
	public void setLid(int lid) {
		Lid = lid;
	}
	public String getLname() {
		return Lname;
	}
	public void setLname(String lname) {
		Lname = lname;
	}
	public String getLsub() {
		return Lsub;
	}
	public void setLsub(String lsub) {
		Lsub = lsub;
	}
	@Override
	public String toString() {
		return "Lecturers [Lid=" + Lid + ", Lname=" + Lname + ", Lsub=" + Lsub + ", Lsal=" + Lsal + "]";
	}
	
	
}

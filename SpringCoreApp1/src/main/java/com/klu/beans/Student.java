package com.klu.beans;

public class Student {
	//primitive props
	private int sid;
	private String sname;
	private String email;
	//non primitive props
	private Course course;
	private City address;
	
	public void setAddress(City address) {
		this.address = address;
	}
	public void setCourse(Course course) {
		this.course = course;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	//method to get student details
	public void getStudentDetails() {
		System.out.println("Student Id :"+sid);
		System.out.println("Student name :"+sname);
		System.out.println("Student email :"+email);
		course.getCourseDetails();
		address.getCityDetails();
	}
	
}

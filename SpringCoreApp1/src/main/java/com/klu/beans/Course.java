package com.klu.beans;


public class Course {
	private String cid;
	private String cname;
	public void setCid(String cid) {
		this.cid = cid;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public void getCourseDetails() {
		System.out.println("Course Name:"+cname);
		System.out.println("Course Id:"+cid);
	}

}

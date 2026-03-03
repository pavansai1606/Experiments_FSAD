package com.klu.beans;

public class Department {
	private String deptId;
	private String deptName;
	public Department(String deptId, String deptName) {
		super();
		this.deptId = deptId;
		this.deptName = deptName;
	}
	public void getDeptDetails() {
		System.out.println("Dept Name: "+deptName);
		System.out.println("Dept Id: "+deptId);
	}
}

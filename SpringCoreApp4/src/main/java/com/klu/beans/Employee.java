package com.klu.beans;

public class Employee {
	private String eId;
	private String eName;
	private String desig;
	private String sal;
	private Department deptm;
	public Employee(String eId, String eName, String desig, String sal, Department dept) {
		super();
		this.eId = eId;
		this.eName = eName;
		this.desig = desig;
		this.sal = sal;
		this.deptm = dept;
	}
	public void getEmployeeDetails() {
		System.out.println("EMployee Id: "+eId);
		System.out.println("Employee Name: "+eName);
		System.out.println("Employee Designation: "+desig);
		System.out.println("Employee Salary :"+sal);
		deptm.getDeptDetails();
	}
}

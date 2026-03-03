package com.klu.beans;

public class Address {
	private String street;
	private String city;
	private String state;
	public void setStreet(String s) {
		this.street=s;
	}
	public void setCity(String c) {
		this.city=c;
	}
	public void setState(String s) {
		this.state=s;
		}
	public void getAddress() {
		System.out.println("Street :"+this.street);
		System.out.println("City: "+this.city);
		System.out.println("State: "+this.state);
	}

}

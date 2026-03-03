package com.klu.beans;

public class City {
	private String ctname;
	private String street;
	private String state;
	public void setCtname(String ctname) {
		this.ctname = ctname;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public void setState(String state) {
		this.state = state;
	}
	public void getCityDetails() {
		System.out.println("Street Name:"+street);
		System.out.println("City Name:"+ctname);
		System.out.println("State Name:"+state);
	}

}

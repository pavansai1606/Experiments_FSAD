package com.klu.beans;

public class Product {
	private int pid;
	private String pname;
	private double price;
	public Product(int pid, String pname, double price) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.price = price;
	}
	//constructor dependency approach
	public void getProductDetails() {
		System.out.println("Product Id:"+pid);
		System.out.println("Product Name:"+pname);
		System.out.println("Product Price:"+price);
	}

}

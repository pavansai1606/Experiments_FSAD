package com.klu.beans;

import org.springframework.beans.factory.annotation.Autowired;

public class Customer {
	private int cid;
	private String cname;
	
	private Product product;
	//setter injection using @Autowired for product dependency
	public void setCid(int cid) {
		this.cid = cid;
	}

	public void setCname(String cname) {
		this.cname = cname;
	}
	@Autowired
	public void setProduct(Product product) {
		this.product = product;
	}
	public void getCustomerDetails() {
		System.out.println("Customer Id:"+cid);
		System.out.println("Customer Name:"+cname);
		product.getProductDetails();
	}
	
}

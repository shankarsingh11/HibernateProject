package com.hibernate.entity;

import jakarta.persistence.Entity;

@Entity
public class Product {
	
	private Integer pId;
	private String pname;
	private Integer price;
	private Integer qty;
	
	
	public Product() {
		
		System.out.println("zero arg:: used by hibernate");
	}
	
	public Integer getpId() {
		return pId;
	}
	public void setpId(Integer pId) {
		this.pId = pId;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public Integer getPrice() {
		return price;
	}
	public void setPrice(Integer price) {
		this.price = price;
	}
	public Integer getQty() {
		return qty;
	}
	public void setQty(Integer qty) {
		this.qty = qty;
	}
	@Override
	public String toString() {
		return "Product [pId=" + pId + ", pname=" + pname + ", price=" + price + ", qty=" + qty + "]";
	}
	
	

}

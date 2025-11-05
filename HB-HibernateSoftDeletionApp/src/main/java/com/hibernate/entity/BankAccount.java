package com.hibernate.entity;

import org.hibernate.annotations.SQLDelete; 
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="bankaccount")
@SQLDelete(sql="SELECT * FROM bankaccount WHERE status NOT IN ('closed', 'blocked')") 
public class BankAccount {
	
	@Id
	private Integer accno;
	private String holderName;
	private Float balance;
	private String status;
	
	static {
		System.out.println("BankAccount.class file is loaded...");
	}
	
	public BankAccount()
	{
		System.out.println("used by hibernate..");
	}
	
	
	
	public Integer getAccno() {
		return accno;
	}
	public void setAccno(Integer accno) {
		this.accno = accno;
	}
	public String getHolderName() {
		return holderName;
	}
	public void setHolderName(String holderName) {
		this.holderName = holderName;
	}
	public Float getBalance() {
		return balance;
	}
	public void setBalance(Float balance) {
		this.balance = balance;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}


	@Override
	public String toString() {
		return "BankAccount [accno=" + accno + ", holderName=" + holderName + ", balance=" + balance + ", status="
				+ status + "]";
	}
	
	

}

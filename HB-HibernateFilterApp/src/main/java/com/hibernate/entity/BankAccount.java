package com.hibernate.entity;


import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="bankaccount")

@FilterDef(
	    name = "FILTER_BANK_ACCOUNT_STATUS",
	    parameters = {
	        @ParamDef(name = "accType1", type = String.class),
	        @ParamDef(name = "accType2", type = String.class)
	    }
	)


@Filter(
	    name = "FILTER_BANK_ACCOUNT_STATUS",
	    condition = "CAST(status AS CHAR) NOT IN (:accType1, :accType2)"
	)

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

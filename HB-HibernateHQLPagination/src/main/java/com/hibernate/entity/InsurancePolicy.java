package com.hibernate.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="insurancepolicy")
public class InsurancePolicy {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer pId;
	private String pName;
	private String company;
	private String pType;
	private Integer tenure;
	
	static {
		System.out.println("InsurancePolicy.class file is loaded...");
	}
	
	public InsurancePolicy() {
		
		
		System.out.println("used by hibernate....");
	}

	public Integer getpId() {
		return pId;
	}

	public void setpId(Integer pId) {
		this.pId = pId;
	}

	public String getpName() {
		return pName;
	}

	public void setpName(String pName) {
		this.pName = pName;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getpType() {
		return pType;
	}

	public void setpType(String pType) {
		this.pType = pType;
	}

	public Integer getTenure() {
		return tenure;
	}

	public void setTenure(Integer tenure) {
		this.tenure = tenure;
	}

	@Override
	public String toString() {
		return "InsurancePolicy [pId=" + pId + ", pName=" + pName + ", company=" + company + ", pType=" + pType
				+ ", tenure=" + tenure + "]";
	}
	
	
	

}

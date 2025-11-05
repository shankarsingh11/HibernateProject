package com.hibernate.entity;

import java.io.Serializable;

import org.hibernate.annotations.NamedNativeQuery;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@NamedNativeQuery(name="GET_ALL_POLICIES",query="Select pId,pName, pType, tenure From InsurancePolicy Where pType=?")
public class InsurancePolicy implements Serializable {
	
	static {
		System.out.println("InsurancePolicy.class file is loaded..");
	}

	
	public InsurancePolicy() {
		System.out.println("INSURANCEPOLICY OBJECT USED  BY HIBERNATE: ZERO PARA CONSTRUCTOR");
	}
	
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pId;
	private String pName;
	private String pType;
	private Integer tenure;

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
		return "InsurancePolicy [pId=" + pId + ", pName=" + pName + ", pType=" + pType + ", tenure=" + tenure + "]";
	}



}
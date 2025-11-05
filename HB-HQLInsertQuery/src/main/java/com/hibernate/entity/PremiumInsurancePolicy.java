package com.hibernate.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;

@Entity
@NamedQuery(name = "HQL_TRANSFER_POLICIES", query = "INSERT INTO PremiumInsurancePolicy (pId, pName, pType, tenure)"
		+"SELECT p.pId, p.pName, p.pType, p.tenure FROM InsurancePolicy p WHERE tenure>=:min")

public class PremiumInsurancePolicy implements Serializable {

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
		return "InsurancePolicy [pId=" + pId + ", pName=" + pName + ", pType=" + pType + ", tenure=" + tenure
				+ ", count=" + "]";
	}

}
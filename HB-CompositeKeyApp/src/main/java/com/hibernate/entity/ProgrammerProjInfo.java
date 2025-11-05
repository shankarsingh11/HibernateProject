package com.hibernate.entity;

import java.io.Serializable;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;

@Entity
public class ProgrammerProjInfo implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private ProgrammerProjId id;

	private String pName;
	private Integer deptno;
	private String projName;

	public ProgrammerProjId getId() {
		return id;
	}

	public void setId(ProgrammerProjId id) {
		this.id = id;
	}

	public String getpName() {
		return pName;
	}

	public void setpName(String pName) {
		this.pName = pName;
	}

	public Integer getDeptno() {
		return deptno;
	}

	public void setDeptno(Integer deptno) {
		this.deptno = deptno;
	}

	public String getProjName() {
		return projName;
	}

	public void setProjName(String projName) {
		this.projName = projName;
	}

	@Override
	public String toString() {
		return "ProgrammerProjInfo [id=" + id + ", pName=" + pName + ", deptno=" + deptno + ", projName=" + projName
				+ "]";
	}

}

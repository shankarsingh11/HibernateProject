package com.hibernate.entity;

import java.io.Serializable;

import jakarta.persistence.Embeddable;

@Embeddable
public class ProgrammerProjId implements Serializable {

	private static final long serialVersionUID = 1L;

	private Integer pId;
	private Integer projId;

	public Integer getpId() {
		return pId;
	}

	public void setpId(Integer pId) {
		this.pId = pId;
	}

	public Integer getProjId() {
		return projId;
	}

	public void setProjId(Integer projId) {
		this.projId = projId;
	}

	@Override
	public String toString() {
		return "ProgrammerProjId [pId=" + pId + ", projId=" + projId + "]";
	}

}

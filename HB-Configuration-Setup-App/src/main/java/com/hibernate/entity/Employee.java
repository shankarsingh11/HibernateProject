package com.hibernate.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

@Entity
@Table(name="Employee")
public class Employee {
	
	@Id
	@Column
	private int Id;
	@Column(length = 30)
	private String firstName;
	@Column(length = 20)
	private String lastName;
	@Column(length = 10)
	private String gender;
	@Column(length = 10)
	private String contactNo;
	@Column()
	private String emailId;
	@Column
	private String dob;
	@Column
	private String department;
	@Column
	private String designation;
	@Column
	private int salary;
	@Column
	private String dateofJoining;
	@Column
	private String status;
	@Column
	private String address;
	
	
	public Employee()
	{
		System.out.println("hibernate call zero argumnet constructor internally..");
	}


	public int getId() {
		return Id;
	}


	public void setId(int id) {
		Id = id;
	}


	public String getFirstName() {
		return firstName;
	}


	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}


	public String getLastName() {
		return lastName;
	}


	public void setLastName(String lastName) {
		this.lastName = lastName;
	}


	public String getGender() {
		return gender;
	}


	public void setGender(String gender) {
		this.gender = gender;
	}


	public String getContactNo() {
		return contactNo;
	}


	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}


	public String getEmailId() {
		return emailId;
	}


	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}


	public String getDob() {
		return dob;
	}


	public void setDob(String dob) {
		this.dob = dob;
	}


	public String getDepartment() {
		return department;
	}


	public void setDepartment(String department) {
		this.department = department;
	}


	public String getDesignation() {
		return designation;
	}


	public void setDesignation(String designation) {
		this.designation = designation;
	}


	public int getSalary() {
		return salary;
	}


	public void setSalary(int salary) {
		this.salary = salary;
	}


	public String getDateofJoining() {
		return dateofJoining;
	}


	public void setDateofJoining(String dateofJoining) {
		this.dateofJoining = dateofJoining;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	@Override
	public String toString() {
		return "Employee [Id=" + Id + ", firstName=" + firstName + ", lastName=" + lastName + ", gender=" + gender
				+ ", contactNo=" + contactNo + ", emailId=" + emailId + ", dob=" + dob + ", department=" + department
				+ ", designation=" + designation + ", salary=" + salary + ", dateofJoining=" + dateofJoining
				+ ", status=" + status + ", address=" + address + "]";
	}

	
	
	
	

}

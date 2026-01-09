package com.project2.Hibernate2;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "customer_table")
public class Customer {
	@Id
	@Column(name = "cust_id")
	private Integer custId;
	@Column(name = "cust_name")
	private String custName;
	@Column(name = "cust_dept")
	private String custDept;
	@Column(name = "cust_email")
	private String custEmail;
	@Column(name = "cust_salary")
	private Double custSalary;
	public Customer() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Customer(Integer custId, String custName, String custDept, String custEmail, Double custSalary) {
		super();
		this.custId = custId;
		this.custName = custName;
		this.custDept = custDept;
		this.custEmail = custEmail;
		this.custSalary = custSalary;
	}
	public Integer getCustId() {
		return custId;
	}
	public void setCustId(Integer custId) {
		this.custId = custId;
	}
	public String getCustName() {
		return custName;
	}
	public void setCustName(String custName) {
		this.custName = custName;
	}
	public String getCustDept() {
		return custDept;
	}
	public void setCustDept(String custDept) {
		this.custDept = custDept;
	}
	public String getCustEmail() {
		return custEmail;
	}
	public void setCustEmail(String custEmail) {
		this.custEmail = custEmail;
	}
	public Double getCustSalary() {
		return custSalary;
	}
	public void setCustSalary(Double custSalary) {
		this.custSalary = custSalary;
	}
	@Override
	public String toString() {
		return "Customer [custId=" + custId + ", custName=" + custName + ", custDept=" + custDept + ", custEmail="
				+ custEmail + ", custSalary=" + custSalary + "]";
	}
	
	
	

}

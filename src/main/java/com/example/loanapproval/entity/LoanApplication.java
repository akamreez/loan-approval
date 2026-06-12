package com.example.loanapproval.entity;

import jakarta.persistence.*;

@Entity
public class LoanApplication {
	
	@Id
	@GeneratedValue
	private int id;
	
	private String name;
	
	
	private int age;
	
	
	private String occupation;
	
	
	private int salary;
	
	
	private int creditScore;
	
	@Enumerated(EnumType.STRING)
	private LoanStatus status;
	
	
	private String reason; // this will help user to know why application is rejected
	
	public LoanApplication() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getOccupation() {
		return occupation;
	}

	public void setOccupation(String occupation) {
		this.occupation = occupation;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public int getCreditScore() {
		return creditScore;
	}

	public void setCreditScore(int creditScore) {
		this.creditScore = creditScore;
	}

	public LoanStatus getStatus() {
		return status;
	}

	public void setStatus(LoanStatus status) {
		this.status = status;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	
	

}

package com.drools.model;

public class LoanRequest {
    private String customerId;
    private int age;
    private double income;
    private int creditScore;
    private double loanAmount;
    private boolean salaried;
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public double getIncome() {
		return income;
	}
	public void setIncome(double income) {
		this.income = income;
	}
	public int getCreditScore() {
		return creditScore;
	}
	public void setCreditScore(int creditScore) {
		this.creditScore = creditScore;
	}
	public double getLoanAmount() {
		return loanAmount;
	}
	public void setLoanAmount(double loanAmount) {
		this.loanAmount = loanAmount;
	}
	public boolean isSalaried() {
		return salaried;
	}
	public void setSalaried(boolean salaried) {
		this.salaried = salaried;
	}
    
    
}

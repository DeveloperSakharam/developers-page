package com.drools.model;


public class LoanDecision {
    private boolean approved;
    private double interestRate;
    private String riskCategory;
    private String decisionReason;
    
	public boolean isApproved() {
		return approved;
	}
	public void setApproved(boolean approved) {
		this.approved = approved;
	}
	public double getInterestRate() {
		return interestRate;
	}
	public void setInterestRate(double interestRate) {
		this.interestRate = interestRate;
	}
	public String getRiskCategory() {
		return riskCategory;
	}
	public void setRiskCategory(String riskCategory) {
		this.riskCategory = riskCategory;
	}
	public String getDecisionReason() {
		return decisionReason;
	}
	public void setDecisionReason(String decisionReason) {
		this.decisionReason = decisionReason;
	}
    
    
}

package com.loanmanagement.model;

public class LoanProcessingData {

    private long requestedAmount;
    private double annualInterestRate;
    private int tenureMonths;
    private String status;

    public LoanProcessingData(
            long requestedAmount,
            double annualInterestRate,
            int tenureMonths,
            String status) {

        this.requestedAmount = requestedAmount;
        this.annualInterestRate = annualInterestRate;
        this.tenureMonths = tenureMonths;
        this.status = status;
    }

    public long getRequestedAmount() {
        return requestedAmount;
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public int getTenureMonths() {
        return tenureMonths;
    }

    public String getStatus() {
        return status;
    }
}


package com.loanmanagement.model;

public class LoanApplicationRecord {

    private int applicationId;
    private String loanType;
    private long requestedAmount;
    private int tenureMonths;
    private double interestRate;
    private String purpose;
    private String applicationDate;
    private String status;

    public LoanApplicationRecord(
            int applicationId,
            String loanType,
            long requestedAmount,
            int tenureMonths,
            double interestRate,
            String purpose,
            String applicationDate,
            String status) {

        this.applicationId = applicationId;
        this.loanType = loanType;
        this.requestedAmount = requestedAmount;
        this.tenureMonths = tenureMonths;
        this.interestRate = interestRate;
        this.purpose = purpose;
        this.applicationDate = applicationDate;
        this.status = status;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public String getLoanType() {
        return loanType;
    }

    public long getRequestedAmount() {
        return requestedAmount;
    }

    public int getTenureMonths() {
        return tenureMonths;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getPurpose() {
        return purpose;
    }

    public String getApplicationDate() {
        return applicationDate;
    }

    public String getStatus() {
        return status;
    }
}

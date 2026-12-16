
package com.loanmanagement.model;

public class AdminLoanApplicationRecord {

    private int applicationId;
    private String customerName;
    private String loanType;
    private double requestedAmount;
    private int tenureMonths;
    private double interestRate;
    private String applicationDate;
    private String status;

    public AdminLoanApplicationRecord(
            int applicationId,
            String customerName,
            String loanType,
            double requestedAmount,
            int tenureMonths,
            double interestRate,
            String applicationDate,
            String status) {

        this.applicationId = applicationId;
        this.customerName = customerName;
        this.loanType = loanType;
        this.requestedAmount = requestedAmount;
        this.tenureMonths = tenureMonths;
        this.interestRate = interestRate;
        this.applicationDate = applicationDate;
        this.status = status;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getLoanType() {
        return loanType;
    }

    public double getRequestedAmount() {
        return requestedAmount;
    }

    public int getTenureMonths() {
        return tenureMonths;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getApplicationDate() {
        return applicationDate;
    }

    public String getStatus() {
        return status;
    }
}

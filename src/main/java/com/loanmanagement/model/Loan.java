package com.loanmanagement.model;

public abstract class Loan {

    private int applicationId;
    private int customerId;
    private String loanType;
    private long requestedAmount;
    private int tenureMonths;
    private double annualInterestRate;
    private String purpose;
    private String applicationDate;
    private String status;
    private String decisionNote;
    private int moratoriumMonths;
    private String disbursementDate;
    private String repaymentStartDate;
    private long emiAmount;

    public Loan(int applicationId, int customerId,
                String loanType, long requestedAmount,
                int tenureMonths, double annualInterestRate,
                String purpose, String applicationDate,
                String status, String decisionNote,
                int moratoriumMonths, String disbursementDate,
                String repaymentStartDate, long emiAmount) {

        this.applicationId = applicationId;
        this.customerId = customerId;
        this.loanType = loanType;
        this.requestedAmount = requestedAmount;
        this.tenureMonths = tenureMonths;
        this.annualInterestRate = annualInterestRate;
        this.purpose = purpose;
        this.applicationDate = applicationDate;
        this.status = status;
        this.decisionNote = decisionNote;
        this.moratoriumMonths = moratoriumMonths;
        this.disbursementDate = disbursementDate;
        this.repaymentStartDate = repaymentStartDate;
        this.emiAmount = emiAmount;
    }

    public abstract void displayLoanDetails();

    public int getApplicationId() {
        return applicationId;
    }

    public int getCustomerId() {
        return customerId;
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

    public double getAnnualInterestRate() {
        return annualInterestRate;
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

    public String getDecisionNote() {
        return decisionNote;
    }

    public int getMoratoriumMonths() {
        return moratoriumMonths;
    }

    public String getDisbursementDate() {
        return disbursementDate;
    }

    public String getRepaymentStartDate() {
        return repaymentStartDate;
    }

    public long getEmiAmount() {
        return emiAmount;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setDecisionNote(String decisionNote) {
        this.decisionNote = decisionNote;
    }

    public void setMoratoriumMonths(int moratoriumMonths) {
        this.moratoriumMonths = moratoriumMonths;
    }

    public void setDisbursementDate(String disbursementDate) {
        this.disbursementDate = disbursementDate;
    }

    public void setRepaymentStartDate(String repaymentStartDate) {
        this.repaymentStartDate = repaymentStartDate;
    }

    public void setEmiAmount(long emiAmount) {
        this.emiAmount = emiAmount;
    }
}

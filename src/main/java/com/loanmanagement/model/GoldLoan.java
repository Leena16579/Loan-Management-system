package com.loanmanagement.model;

public class GoldLoan extends Loan {

    private String goldDescription;
    private double grossWeightGrams;
    private String purity;
    private long assessedValue;
    private long requestedLoanAmount;

    public GoldLoan(
            int applicationId,
            int customerId,
            long requestedAmount,
            int tenureMonths,
            double annualInterestRate,
            String purpose,
            String applicationDate,
            String status,
            String decisionNote,
            int moratoriumMonths,
            String disbursementDate,
            String repaymentStartDate,
            long emiAmount,
            String goldDescription,
            double grossWeightGrams,
            String purity,
            long assessedValue,
            long requestedLoanAmount) {

        super(applicationId, customerId, "GOLD",
              requestedAmount, tenureMonths,
              annualInterestRate, purpose,
              applicationDate, status, decisionNote,
              moratoriumMonths, disbursementDate,
              repaymentStartDate, emiAmount);

        this.goldDescription = goldDescription;
        this.grossWeightGrams = grossWeightGrams;
        this.purity = purity;
        this.assessedValue = assessedValue;
        this.requestedLoanAmount = requestedLoanAmount;
    }

    public String getGoldDescription() {
        return goldDescription;
    }

    public double getGrossWeightGrams() {
        return grossWeightGrams;
    }

    public String getPurity() {
        return purity;
    }

    public long getAssessedValue() {
        return assessedValue;
    }

    public long getRequestedLoanAmount() {
        return requestedLoanAmount;
    }

    public void setGoldDescription(String goldDescription) {
        this.goldDescription = goldDescription;
    }

    public void setGrossWeightGrams(double grossWeightGrams) {
        this.grossWeightGrams = grossWeightGrams;
    }

    public void setPurity(String purity) {
        this.purity = purity;
    }

    public void setAssessedValue(long assessedValue) {
        this.assessedValue = assessedValue;
    }

    public void setRequestedLoanAmount(long requestedLoanAmount) {
        this.requestedLoanAmount = requestedLoanAmount;
    }

    @Override
    public void displayLoanDetails() {

        System.out.println("GOLD LOAN DETAILS");
        System.out.println("Application ID: " + getApplicationId());
        System.out.println("Loan Amount: Rs. " + getRequestedAmount());
        System.out.println("Gold Description: " + goldDescription);
        System.out.println("Gross Weight: " + grossWeightGrams + " grams");
        System.out.println("Purity: " + purity);
        System.out.println("Assessed Value: Rs. " + assessedValue);
        System.out.println("Requested Loan Amount: Rs. "
                + requestedLoanAmount);
    }
}

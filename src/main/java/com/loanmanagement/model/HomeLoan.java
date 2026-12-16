package com.loanmanagement.model;

public class HomeLoan extends Loan {

    private String propertyAddress;
    private long propertyValue;
    private long downPayment;
    private String employmentType;
    private long monthlyIncome;

    public HomeLoan(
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
            String propertyAddress,
            long propertyValue,
            long downPayment,
            String employmentType,
            long monthlyIncome) {

        super(applicationId, customerId, "HOME",
              requestedAmount, tenureMonths,
              annualInterestRate, purpose,
              applicationDate, status, decisionNote,
              moratoriumMonths, disbursementDate,
              repaymentStartDate, emiAmount);

        this.propertyAddress = propertyAddress;
        this.propertyValue = propertyValue;
        this.downPayment = downPayment;
        this.employmentType = employmentType;
        this.monthlyIncome = monthlyIncome;
    }

    public String getPropertyAddress() {
        return propertyAddress;
    }

    public long getPropertyValue() {
        return propertyValue;
    }

    public long getDownPayment() {
        return downPayment;
    }

    public String getEmploymentType() {
        return employmentType;
    }

    public long getMonthlyIncome() {
        return monthlyIncome;
    }

    public void setPropertyAddress(String propertyAddress) {
        this.propertyAddress = propertyAddress;
    }

    public void setPropertyValue(long propertyValue) {
        this.propertyValue = propertyValue;
    }

    public void setDownPayment(long downPayment) {
        this.downPayment = downPayment;
    }

    public void setEmploymentType(String employmentType) {
        this.employmentType = employmentType;
    }

    public void setMonthlyIncome(long monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }

    @Override
    public void displayLoanDetails() {

        System.out.println("HOME LOAN DETAILS");
        System.out.println("Application ID: " + getApplicationId());
        System.out.println("Loan Amount: Rs. " + getRequestedAmount());
        System.out.println("Property Address: " + propertyAddress);
        System.out.println("Property Value: Rs. " + propertyValue);
        System.out.println("Down Payment: Rs. " + downPayment);
        System.out.println("Employment Type: " + employmentType);
        System.out.println("Monthly Income: Rs. " + monthlyIncome);
    }
}

package com.loanmanagement.model;

public class CustomerLoanBalance {

    private int applicationId;
    private String loanType;
    private long emiAmount;
    private int totalInstallments;
    private int installmentsPaid;
    private int remainingInstallments;
    private long totalAmountPaid;
    private long remainingAmount;

    public CustomerLoanBalance(
            int applicationId,
            String loanType,
            long emiAmount,
            int totalInstallments,
            int installmentsPaid,
            int remainingInstallments,
            long totalAmountPaid,
            long remainingAmount) {

        this.applicationId = applicationId;
        this.loanType = loanType;
        this.emiAmount = emiAmount;
        this.totalInstallments = totalInstallments;
        this.installmentsPaid = installmentsPaid;
        this.remainingInstallments = remainingInstallments;
        this.totalAmountPaid = totalAmountPaid;
        this.remainingAmount = remainingAmount;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public String getLoanType() {
        return loanType;
    }

    public long getEmiAmount() {
        return emiAmount;
    }

    public int getTotalInstallments() {
        return totalInstallments;
    }

    public int getInstallmentsPaid() {
        return installmentsPaid;
    }

    public int getRemainingInstallments() {
        return remainingInstallments;
    }

    public long getTotalAmountPaid() {
        return totalAmountPaid;
    }

    public long getRemainingAmount() {
        return remainingAmount;
    }
}

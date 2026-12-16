package com.loanmanagement.model;

public class AdminRepaymentRecord {

    private int repaymentId;
    private int applicationId;
    private String customerName;
    private String loanType;
    private int installmentNumber;
    private String dueDate;
    private long amountPaid;
    private String paymentDate;
    private String paymentMode;
    private String referenceNote;

    public AdminRepaymentRecord(
            int repaymentId,
            int applicationId,
            String customerName,
            String loanType,
            int installmentNumber,
            String dueDate,
            long amountPaid,
            String paymentDate,
            String paymentMode,
            String referenceNote) {

        this.repaymentId = repaymentId;
        this.applicationId = applicationId;
        this.customerName = customerName;
        this.loanType = loanType;
        this.installmentNumber = installmentNumber;
        this.dueDate = dueDate;
        this.amountPaid = amountPaid;
        this.paymentDate = paymentDate;
        this.paymentMode = paymentMode;
        this.referenceNote = referenceNote;
    }

    public int getRepaymentId() {
        return repaymentId;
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

    public int getInstallmentNumber() {
        return installmentNumber;
    }

    public String getDueDate() {
        return dueDate;
    }

    public long getAmountPaid() {
        return amountPaid;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public String getReferenceNote() {
        return referenceNote;
    }
}

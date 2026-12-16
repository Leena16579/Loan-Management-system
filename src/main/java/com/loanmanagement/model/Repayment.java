package com.loanmanagement.model;

public class Repayment {

    private int repaymentId;
    private int applicationId;
    private int installmentNumber;
    private String dueDate;
    private long amountPaid;
    private String paymentDate;
    private String paymentMode;
    private String referenceNote;

    public Repayment(
            int repaymentId,
            int applicationId,
            int installmentNumber,
            String dueDate,
            long amountPaid,
            String paymentDate,
            String paymentMode,
            String referenceNote) {

        this.repaymentId = repaymentId;
        this.applicationId = applicationId;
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

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public void setAmountPaid(long amountPaid) {
        this.amountPaid = amountPaid;
    }

    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public void setReferenceNote(String referenceNote) {
        this.referenceNote = referenceNote;
    }
}

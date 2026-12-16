package com.loanmanagement.model;

public class RepaymentScheduleRecord {

    private int applicationId;
    private String customerName;
    private String loanType;
    private int installmentNumber;
    private String dueDate;
    private long emiAmount;
    private String status;
    private String paymentDate;

    public RepaymentScheduleRecord(
            int applicationId,
            String customerName,
            String loanType,
            int installmentNumber,
            String dueDate,
            long emiAmount,
            String status,
            String paymentDate) {

        this.applicationId = applicationId;
        this.customerName = customerName;
        this.loanType = loanType;
        this.installmentNumber = installmentNumber;
        this.dueDate = dueDate;
        this.emiAmount = emiAmount;
        this.status = status;
        this.paymentDate = paymentDate;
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

    public long getEmiAmount() {
        return emiAmount;
    }

    public String getStatus() {
        return status;
    }

    public String getPaymentDate() {
        return paymentDate;
    }
}

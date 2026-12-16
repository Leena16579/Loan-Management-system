package com.loanmanagement.model;

public class AgriculturalLoan extends Loan {

    private String landOwnership;
    private double landArea;
    private String cropType;
    private String farmingPurpose;
    private String farmingSeason;
    private long estimatedAnnualIncome;

    public AgriculturalLoan(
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
            String landOwnership,
            double landArea,
            String cropType,
            String farmingPurpose,
            String farmingSeason,
            long estimatedAnnualIncome) {

        super(applicationId, customerId, "AGRICULTURAL",
              requestedAmount, tenureMonths,
              annualInterestRate, purpose,
              applicationDate, status, decisionNote,
              moratoriumMonths, disbursementDate,
              repaymentStartDate, emiAmount);

        this.landOwnership = landOwnership;
        this.landArea = landArea;
        this.cropType = cropType;
        this.farmingPurpose = farmingPurpose;
        this.farmingSeason = farmingSeason;
        this.estimatedAnnualIncome = estimatedAnnualIncome;
    }

    public String getLandOwnership() {
        return landOwnership;
    }

    public double getLandArea() {
        return landArea;
    }

    public String getCropType() {
        return cropType;
    }

    public String getFarmingPurpose() {
        return farmingPurpose;
    }

    public String getFarmingSeason() {
        return farmingSeason;
    }

    public long getEstimatedAnnualIncome() {
        return estimatedAnnualIncome;
    }

    public void setLandOwnership(String landOwnership) {
        this.landOwnership = landOwnership;
    }

    public void setLandArea(double landArea) {
        this.landArea = landArea;
    }

    public void setCropType(String cropType) {
        this.cropType = cropType;
    }

    public void setFarmingPurpose(String farmingPurpose) {
        this.farmingPurpose = farmingPurpose;
    }

    public void setFarmingSeason(String farmingSeason) {
        this.farmingSeason = farmingSeason;
    }

    public void setEstimatedAnnualIncome(long estimatedAnnualIncome) {
        this.estimatedAnnualIncome = estimatedAnnualIncome;
    }

    @Override
    public void displayLoanDetails() {

        System.out.println("AGRICULTURAL LOAN DETAILS");
        System.out.println("Application ID: " + getApplicationId());
        System.out.println("Loan Amount: Rs. " + getRequestedAmount());
        System.out.println("Land Ownership: " + landOwnership);
        System.out.println("Land Area: " + landArea);
        System.out.println("Crop Type: " + cropType);
        System.out.println("Farming Purpose: " + farmingPurpose);
        System.out.println("Farming Season: " + farmingSeason);
        System.out.println("Estimated Annual Income: Rs. "
                + estimatedAnnualIncome);
    }
}

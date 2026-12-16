package com.loanmanagement.model;

public class StudentLoan extends Loan {

    private String institutionName;
    private String courseName;
    private int courseDurationYears;
    private String academicYear;
    private long tuitionFee;
    private long otherEducationExpenses;

    public StudentLoan(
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
            String institutionName,
            String courseName,
            int courseDurationYears,
            String academicYear,
            long tuitionFee,
            long otherEducationExpenses) {

        super(applicationId, customerId, "STUDENT",
              requestedAmount, tenureMonths,
              annualInterestRate, purpose,
              applicationDate, status, decisionNote,
              moratoriumMonths, disbursementDate,
              repaymentStartDate, emiAmount);

        this.institutionName = institutionName;
        this.courseName = courseName;
        this.courseDurationYears = courseDurationYears;
        this.academicYear = academicYear;
        this.tuitionFee = tuitionFee;
        this.otherEducationExpenses = otherEducationExpenses;
    }

    public String getInstitutionName() {
        return institutionName;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCourseDurationYears() {
        return courseDurationYears;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public long getTuitionFee() {
        return tuitionFee;
    }

    public long getOtherEducationExpenses() {
        return otherEducationExpenses;
    }

    public void setInstitutionName(String institutionName) {
        this.institutionName = institutionName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCourseDurationYears(int courseDurationYears) {
        this.courseDurationYears = courseDurationYears;
    }

    public void setAcademicYear(String academicYear) {
        this.academicYear = academicYear;
    }

    public void setTuitionFee(long tuitionFee) {
        this.tuitionFee = tuitionFee;
    }

    public void setOtherEducationExpenses(long otherEducationExpenses) {
        this.otherEducationExpenses = otherEducationExpenses;
    }

    @Override
    public void displayLoanDetails() {

        System.out.println("STUDENT LOAN DETAILS");
        System.out.println("Application ID: " + getApplicationId());
        System.out.println("Loan Amount: Rs. " + getRequestedAmount());
        System.out.println("Institution: " + institutionName);
        System.out.println("Course: " + courseName);
        System.out.println("Course Duration: "
                + courseDurationYears + " years");
        System.out.println("Academic Year: " + academicYear);
        System.out.println("Tuition Fee: Rs. " + tuitionFee);
        System.out.println("Other Education Expenses: Rs. "
                + otherEducationExpenses);
    }
}

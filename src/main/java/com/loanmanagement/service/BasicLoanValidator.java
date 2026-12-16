package com.loanmanagement.service;

import com.loanmanagement.model.Loan;

public class BasicLoanValidator implements LoanValidator {

    @Override
    public boolean validateLoan(Loan loan) throws InvalidLoanException {

        if (loan == null) {
            throw new InvalidLoanException("Loan cannot be null.");
        }

        if (loan.getCustomerId() <= 0) {
            throw new InvalidLoanException("Invalid customer ID.");
        }

        if (loan.getRequestedAmount() <= 0) {
            throw new InvalidLoanException("Loan amount must be greater than zero.");
        }

        if (loan.getTenureMonths() <= 0) {
            throw new InvalidLoanException("Loan tenure must be greater than zero.");
        }

        if (loan.getAnnualInterestRate() < 0) {
            throw new InvalidLoanException("Interest rate cannot be negative.");
        }

        if (loan.getPurpose() == null ||
            loan.getPurpose().trim().isEmpty()) {
            throw new InvalidLoanException("Loan purpose cannot be empty.");
        }

        return true;
    }
}

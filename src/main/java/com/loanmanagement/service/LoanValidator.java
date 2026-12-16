package com.loanmanagement.service;

import com.loanmanagement.model.Loan;

public interface LoanValidator {

    boolean validateLoan(Loan loan) throws InvalidLoanException;

}

package com.loanmanagement;

import com.loanmanagement.model.*;
import com.loanmanagement.service.*;

public class LoanValidationTest {

    public static void main(String[] args) {

        HomeLoan loan = new HomeLoan(
            1, 1, 1000000, 120, 8.5,
            "Home purchase", "2026-11-11", "PENDING",
            "", 3, null, null, 0,
            "Guntur", 1500000, 500000,
            "SALARIED", 50000
        );

        LoanValidator validator = new BasicLoanValidator();

        try {
            boolean result = validator.validateLoan(loan);
            System.out.println("Loan details are valid: " + result);

            validator.validateLoan(null);

        } catch (InvalidLoanException e) {
            System.out.println("Validation Error: " + e.getMessage());
        }
    }
}

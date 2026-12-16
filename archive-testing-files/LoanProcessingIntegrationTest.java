package com.loanmanagement;

import java.time.LocalDate;

import com.loanmanagement.service.LoanProcessingService;
import com.loanmanagement.dao.LoanDAO;

public class LoanProcessingIntegrationTest {

    public static void main(String[] args) {

        System.out.println("Testing Loan Processing Integration\n");

        LoanProcessingService.processLoan(
            3,
            LocalDate.of(2027, 1, 10),
            12
        );

        System.out.println("\nChecking updated loan details:\n");

        LoanDAO loanDAO = new LoanDAO();

        loanDAO.getLoanById(3);
    }
}

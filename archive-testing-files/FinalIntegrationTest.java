package com.loanmanagement;

import com.loanmanagement.dao.LoanDAO;
import com.loanmanagement.dao.RepaymentDAO;
import com.loanmanagement.service.LoanBalanceService;

public class FinalIntegrationTest {

    public static void main(String[] args) {

        int applicationId = 3;

        System.out.println("===== FINAL INTEGRATION TEST =====");

        System.out.println("\n1. COMPLETE LOAN DETAILS");

        LoanDAO loanDAO = new LoanDAO();
        loanDAO.getCompleteLoanDetails(applicationId);

        System.out.println("\n2. LOAN BALANCE DETAILS");

        LoanBalanceService.calculateBalance(applicationId);

        System.out.println("\n3. REPAYMENT DETAILS");

        RepaymentDAO repaymentDAO = new RepaymentDAO();
        repaymentDAO.getRepaymentsByApplicationId(applicationId);

        System.out.println("\n===== TEST COMPLETED =====");
    }
}

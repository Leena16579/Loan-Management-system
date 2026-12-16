package com.loanmanagement;

import com.loanmanagement.dao.LoanDetailsDAO;

public class LoanDetailsDAOTest {

    public static void main(String[] args) {

        LoanDetailsDAO dao = new LoanDetailsDAO();

        System.out.println("Retrieving Gold Loan Details...\n");

        dao.getGoldLoanDetails(4);
    }
}

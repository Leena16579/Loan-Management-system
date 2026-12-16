package com.loanmanagement;

import com.loanmanagement.dao.LoanDAO;

public class LoanDAOTest {

    public static void main(String[] args) {

        LoanDAO loanDAO = new LoanDAO();

        System.out.println("COMPLETE LOAN APPLICATION DETAILS");

        loanDAO.getCompleteLoanDetails(1);
    }
}

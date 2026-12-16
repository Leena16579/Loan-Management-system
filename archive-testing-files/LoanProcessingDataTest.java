package com.loanmanagement;

import com.loanmanagement.dao.LoanDAO;
import com.loanmanagement.model.LoanProcessingData;

public class LoanProcessingDataTest {

    public static void main(String[] args) {

        LoanDAO loanDAO = new LoanDAO();

        LoanProcessingData data =
                loanDAO.getLoanProcessingData(1);

        if (data != null) {

            System.out.println("Loan Processing Data");

            System.out.println("Requested Amount: Rs. "
                    + data.getRequestedAmount());

            System.out.println("Annual Interest Rate: "
                    + data.getAnnualInterestRate() + "%");

            System.out.println("Tenure: "
                    + data.getTenureMonths() + " months");

            System.out.println("Status: "
                    + data.getStatus());

        } else {

            System.out.println("Loan application not found.");
        }
    }
}

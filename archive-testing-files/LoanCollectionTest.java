package com.loanmanagement;

import java.util.ArrayList;
import com.loanmanagement.model.*;

public class LoanCollectionTest {

    public static void main(String[] args) {

        ArrayList<Loan> loans = new ArrayList<>();

        HomeLoan homeLoan = new HomeLoan(
            1, 1, 1000000, 120, 8.5,
            "Home purchase", "2026-11-11", "PENDING",
            "", 3, null, null, 0,
            "Guntur", 1500000, 500000,
            "SALARIED", 50000
        );

        StudentLoan studentLoan = new StudentLoan(
            2, 1, 500000, 48, 9.0,
            "Higher education", "2026-11-11", "PENDING",
            "", 12, null, null, 0,
            "ABC Engineering College", "B.Tech CSE",
            4, "2026-2027", 400000, 100000
        );

        loans.add(homeLoan);
        loans.add(studentLoan);

        System.out.println("Total loan applications: " + loans.size());

        for (Loan loan : loans) {
            loan.displayLoanDetails();
            System.out.println("--------------------");
        }
    }
}

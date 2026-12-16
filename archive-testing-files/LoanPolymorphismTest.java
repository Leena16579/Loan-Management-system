package com.loanmanagement;

import com.loanmanagement.model.*;

public class LoanPolymorphismTest {

    public static void main(String[] args) {

        Loan[] loans = new Loan[4];

        loans[0] = new HomeLoan(
            1, 1, 1000000, 120, 8.5,
            "Home purchase", "2026-11-11", "APPROVED",
            "Approved", 3, "2027-01-10", "2027-04-10",
            12399, "Guntur", 1500000, 500000,
            "SALARIED", 50000
        );

        loans[1] = new AgriculturalLoan(
            2, 1, 200000, 36, 7.5,
            "Crop cultivation", "2026-11-11", "PENDING",
            "", 6, null, null, 0,
            "OWNED", 5.0, "Paddy",
            "Crop cultivation", "Kharif", 200000
        );

        loans[2] = new StudentLoan(
            3, 1, 500000, 48, 9.0,
            "Higher education", "2026-11-11", "PENDING",
            "", 12, null, null, 0,
            "ABC Engineering College", "B.Tech CSE",
            4, "2026-2027", 400000, 100000
        );

        loans[3] = new GoldLoan(
            4, 1, 100000, 12, 10.0,
            "Personal needs", "2026-11-11", "PENDING",
            "", 1, null, null, 0,
            "Gold necklace and bangles", 20.0,
            "22K", 120000, 100000
        );

        for (int i = 0; i < loans.length; i++) {
            loans[i].displayLoanDetails();
            System.out.println("--------------------");
        }
    }
}

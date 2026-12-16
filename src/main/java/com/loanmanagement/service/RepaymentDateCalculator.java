package com.loanmanagement.service;

import java.time.LocalDate;

public class RepaymentDateCalculator {

    public static LocalDate calculateRepaymentStartDate(
            LocalDate disbursementDate,
            int moratoriumMonths) {

        if (disbursementDate == null || moratoriumMonths < 0) {
            throw new IllegalArgumentException("Invalid input!");
        }

        LocalDate repaymentStartDate =
                disbursementDate.plusMonths(moratoriumMonths);

        return repaymentStartDate;
    }

    public static void main(String[] args) {

        LocalDate disbursementDate =
                LocalDate.of(2027, 1, 10);

        int moratoriumMonths = 3;

        LocalDate repaymentStartDate =
                calculateRepaymentStartDate(
                    disbursementDate,
                    moratoriumMonths
                );

        System.out.println(
            "Disbursement Date: " + disbursementDate
        );

        System.out.println(
            "Moratorium Period: " + moratoriumMonths + " months"
        );

        System.out.println(
            "EMI Repayment Start Date: " + repaymentStartDate
        );
    }
}

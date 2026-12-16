package com.loanmanagement.service;

import java.time.LocalDate;

public class RepaymentScheduleCalculator {

    public static LocalDate calculateDueDate(
            LocalDate repaymentStartDate,
            int installmentNumber) {

        if (repaymentStartDate == null || installmentNumber <= 0) {
            throw new IllegalArgumentException("Invalid input!");
        }

        return repaymentStartDate.plusMonths(installmentNumber - 1);
    }

    public static void main(String[] args) {

        LocalDate repaymentStartDate =
                LocalDate.of(2027, 4, 10);

        for (int i = 1; i <= 5; i++) {

            LocalDate dueDate = calculateDueDate(
                    repaymentStartDate, i
            );

            System.out.println(
                "Installment " + i + " Due Date: " + dueDate
            );
        }
    }
}

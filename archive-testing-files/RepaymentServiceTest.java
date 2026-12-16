
package com.loanmanagement;

import java.time.LocalDate;

import com.loanmanagement.service.RepaymentService;
import com.loanmanagement.dao.RepaymentDAO;

public class RepaymentServiceTest {

    public static void main(String[] args) {

        System.out.println("Testing Repayment Service\n");

        String result = RepaymentService.recordPayment(
            1,
            9,
            25000,
            LocalDate.of(2026, 11, 13),
            "UPI",
            "TEST-CARRY-FORWARD-001"
        );

        System.out.println(result);

        System.out.println("\nChecking repayment records:\n");

        RepaymentDAO repaymentDAO = new RepaymentDAO();

        repaymentDAO.getRepaymentsByApplicationId(1);
    }
}

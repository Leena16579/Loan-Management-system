package com.loanmanagement;

import com.loanmanagement.dao.RepaymentDAO;

public class RepaymentDAOTest {

    public static void main(String[] args) {

        RepaymentDAO repaymentDAO = new RepaymentDAO();

        System.out.println("Retrieving Repayment Details...\n");

        repaymentDAO.getRepaymentsByApplicationId(1);
    }
}

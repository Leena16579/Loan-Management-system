package com.loanmanagement.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.loanmanagement.util.DatabaseManager;

public class LoanBalanceService {

    public static void calculateBalance(int applicationId) {

        String query = """
            SELECT
                l.emi_amount,
                l.tenure_months,
                COALESCE(SUM(r.amount_paid), 0) AS total_paid,
                COUNT(r.repayment_id) AS installments_paid
            FROM loan_applications l
            LEFT JOIN repayments r
                ON l.application_id = r.application_id
            WHERE l.application_id = ?
            GROUP BY l.application_id
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(query)) {

            statement.setInt(1, applicationId);

            try (ResultSet result = statement.executeQuery()) {

                if (!result.next()) {
                    System.out.println("Loan application not found!");
                    return;
                }

                long emi = result.getLong("emi_amount");
                int tenure = result.getInt("tenure_months");
                long totalPaid = result.getLong("total_paid");
                int installmentsPaid =
                        result.getInt("installments_paid");

                long totalRepayment = emi * tenure;
                long remainingAmount = totalRepayment - totalPaid;
                int remainingInstallments = tenure - installmentsPaid;

                System.out.println("Loan Balance Details");
                System.out.println("------------------------------");
                System.out.println("Application ID: " + applicationId);
                System.out.println("Monthly EMI: Rs. " + emi);
                System.out.println("Total Repayment: Rs. " + totalRepayment);
                System.out.println("Total Amount Paid: Rs. " + totalPaid);
                System.out.println("Installments Paid: " + installmentsPaid);
                System.out.println("Installments Remaining: "
                        + remainingInstallments);
                System.out.println("Remaining Repayment: Rs. "
                        + remainingAmount);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        calculateBalance(1);
    }
}

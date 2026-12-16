
package com.loanmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.loanmanagement.util.DatabaseManager;

public class DisplayLoanDates {

    public static void main(String[] args) {

        String query = """
            SELECT
                u.username,
                l.application_id,
                l.loan_type,
                l.application_date,
                l.disbursement_date,
                l.repayment_start_date,
                l.tenure_months,
                l.emi_amount,
                l.moratorium_months,
                l.status
            FROM loan_applications l
            JOIN customers c
                ON l.customer_id = c.customer_id
            JOIN users u
                ON c.user_id = u.user_id
            ORDER BY u.username, l.application_id
            """;

        try (Connection connection =
                 DatabaseManager.getConnection();

             PreparedStatement statement =
                 connection.prepareStatement(query);

             ResultSet result = statement.executeQuery()) {

            System.out.println("========== LOAN DETAILS ==========");

            while (result.next()) {

                System.out.println("\nUsername: "
                    + result.getString("username"));

                System.out.println("Application ID: "
                    + result.getInt("application_id"));

                System.out.println("Loan Type: "
                    + result.getString("loan_type"));

                System.out.println("Application Date: "
                    + result.getString("application_date"));

                System.out.println("Disbursement Date: "
                    + result.getString("disbursement_date"));

                System.out.println("Repayment Start Date: "
                    + result.getString("repayment_start_date"));

                System.out.println("Tenure: "
                    + result.getInt("tenure_months"));

                System.out.println("EMI: "
                    + result.getLong("emi_amount"));

                System.out.println("Moratorium Months: "
                    + result.getInt("moratorium_months"));    

                System.out.println("Status: "
                    + result.getString("status"));

                System.out.println("--------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

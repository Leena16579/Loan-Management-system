package com.loanmanagement;

import com.loanmanagement.util.DatabaseManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ResetLoanStatus {

    public static void main(String[] args) {

        try (Connection con = DatabaseManager.getConnection()) {

            String checkQuery = """
                SELECT application_id, status, emi_amount
                FROM loan_applications
                WHERE application_id = 2
                """;

            try (PreparedStatement ps = con.prepareStatement(checkQuery);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    System.out.println("Before Update:");
                    System.out.println("Application ID: " +
                            rs.getInt("application_id"));
                    System.out.println("Status: " +
                            rs.getString("status"));
                    System.out.println("EMI Amount: " +
                            rs.getString("emi_amount"));
                } else {
                    System.out.println("Application ID 2 not found!");
                    return;
                }
            }

            String updateQuery = """
                UPDATE loan_applications
                SET status = 'PENDING'
                WHERE application_id = 2
                AND UPPER(TRIM(status)) = 'APPROVED'
                AND COALESCE(emi_amount, 0) = 0
                """;

            try (PreparedStatement ps = con.prepareStatement(updateQuery)) {

                int rows = ps.executeUpdate();

                System.out.println("Rows Updated: " + rows);
            }

            System.out.println("Status check completed.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package com.loanmanagement;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import com.loanmanagement.util.DatabaseManager;

public class ViewLoanStatuses {

    public static void main(String[] args) {

        String query = """
            SELECT application_id, loan_type, status,
                   disbursement_date, emi_amount
            FROM loan_applications
            ORDER BY application_id
            """;

        try (Connection connection = DatabaseManager.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(query)) {

            while (result.next()) {
                System.out.println(
                    "Application ID: " + result.getInt("application_id")
                );
                System.out.println(
                    "Loan Type: " + result.getString("loan_type")
                );
                System.out.println(
                    "Status: " + result.getString("status")
                );
                System.out.println(
                    "Disbursement Date: " +
                    result.getString("disbursement_date")
                );
                System.out.println(
                    "EMI: " + result.getLong("emi_amount")
                );
                System.out.println("-------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package com.loanmanagement;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import com.loanmanagement.util.DatabaseManager;

public class FinalDatabaseVerification {

    public static void main(String[] args) {

        String query = """
            SELECT
                l.application_id,
                c.full_name,
                l.loan_type,
                l.requested_amount,
                l.status,
                l.emi_amount,
                l.moratorium_months,
                l.disbursement_date,
                l.repayment_start_date,
                COUNT(r.repayment_id) AS installments_paid,
                COALESCE(SUM(r.amount_paid), 0) AS total_paid
            FROM loan_applications l
            JOIN customers c
                ON l.customer_id = c.customer_id
            LEFT JOIN repayments r
                ON l.application_id = r.application_id
            GROUP BY l.application_id
            ORDER BY l.application_id
            """;

        try (Connection connection = DatabaseManager.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(query)) {

            System.out.println("FINAL LOAN DATABASE REPORT");
            System.out.println("============================");

            while (result.next()) {

                System.out.println(
                    "\nApplication ID: " +
                    result.getInt("application_id")
                );

                System.out.println(
                    "Customer: " + result.getString("full_name")
                );

                System.out.println(
                    "Loan Type: " + result.getString("loan_type")
                );

                System.out.println(
                    "Loan Amount: Rs. " +
                    result.getLong("requested_amount")
                );

                System.out.println(
                    "Status: " + result.getString("status")
                );

                System.out.println(
                    "EMI: Rs. " + result.getLong("emi_amount")
                );

                System.out.println(
                    "Moratorium: " +
                    result.getInt("moratorium_months") + " months"
                );

                System.out.println(
                    "Disbursement Date: " +
                    result.getString("disbursement_date")
                );

                System.out.println(
                    "Repayment Start Date: " +
                    result.getString("repayment_start_date")
                );

                System.out.println(
                    "Installments Paid: " +
                    result.getInt("installments_paid")
                );

                System.out.println(
                    "Total Amount Paid: Rs. " +
                    result.getLong("total_paid")
                );

                System.out.println("----------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

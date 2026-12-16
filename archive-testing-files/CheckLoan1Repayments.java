
package com.loanmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.loanmanagement.util.DatabaseManager;

public class CheckLoan1Repayments {

    public static void main(String[] args) {

        String query = """
            SELECT
                application_id,
                installment_number,
                due_date,
                amount_paid,
                payment_date,
                payment_mode,
                reference_note
            FROM repayments
            WHERE application_id = 1
            ORDER BY installment_number
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(query);
             ResultSet result = statement.executeQuery()) {

            System.out.println("HOME LOAN - APPLICATION ID 1");
            System.out.println("--------------------------------");

            while (result.next()) {

                System.out.println(
                    "Installment: " +
                    result.getInt("installment_number")
                );

                System.out.println(
                    "Due Date: " +
                    result.getString("due_date")
                );

                System.out.println(
                    "Amount Paid: Rs. " +
                    result.getLong("amount_paid")
                );

                System.out.println(
                    "Payment Date: " +
                    result.getString("payment_date")
                );

                System.out.println(
                    "Payment Mode: " +
                    result.getString("payment_mode")
                );

                System.out.println(
                    "Reference: " +
                    result.getString("reference_note")
                );

                System.out.println("--------------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


package com.loanmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.loanmanagement.util.DatabaseManager;

public class FixRepaymentDueDate {

    public static void main(String[] args) {

        String query = """
            UPDATE repayments
            SET due_date = ?
            WHERE application_id = ?
            AND installment_number = ?
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement =
                 connection.prepareStatement(query)) {

            statement.setString(1, "2025-05-13");
            statement.setInt(2, 1);
            statement.setInt(3, 2);

            int updated = statement.executeUpdate();

            System.out.println(
                updated == 1
                    ? "Installment 2 due date fixed successfully!"
                    : "No matching repayment record found."
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


package com.loanmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.loanmanagement.util.DatabaseManager;

public class FixHomeLoanApplicationDate {

    public static void main(String[] args) {

        String query = """
            UPDATE loan_applications
            SET application_date = ?
            WHERE application_id = 1
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(query)) {

            statement.setString(1, "2024-12-15 10:00:00");

            int updated = statement.executeUpdate();

            if (updated == 1) {
                System.out.println(
                    "Application date updated successfully!"
                );
            } else {
                System.out.println("Application ID 1 not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
package com.loanmanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UpdateDecisionNote {

    public static void main(String[] args) {

        String url = "jdbc:sqlite:loan_management.db";

        String sql = """
            UPDATE loan_applications
            SET decision_note = ?
            WHERE application_id = ?
            """;

        try (
            Connection connection = DriverManager.getConnection(url);
            PreparedStatement statement =
                connection.prepareStatement(sql)
        ) {

            statement.setString(
                1,
                "Gold collateral value is insufficient for the requested loan amount."
            );

            statement.setInt(2, 4);

            int rowsUpdated = statement.executeUpdate();

            if (rowsUpdated == 1) {
                System.out.println("Decision note updated successfully!");
            } else {
                System.out.println("Application ID not found.");
            }

            String query = """
                SELECT application_id, status, decision_note
                FROM loan_applications
                WHERE application_id = 4
                """;

            try (
                PreparedStatement check =
                    connection.prepareStatement(query);
                ResultSet result = check.executeQuery()
            ) {
                if (result.next()) {
                    System.out.println("Application ID: " +
                        result.getInt("application_id"));

                    System.out.println("Status: " +
                        result.getString("status"));

                    System.out.println("Decision Note: " +
                        result.getString("decision_note"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

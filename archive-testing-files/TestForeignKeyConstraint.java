package com.loanmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.loanmanagement.util.DatabaseManager;

public class TestForeignKeyConstraint {

    public static void main(String[] args) {

        String query = """
            INSERT INTO customers
            (user_id, full_name, email, phone, date_of_birth, address)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, -999);
            statement.setString(2, "Test Customer");
            statement.setString(3, "test@example.com");
            statement.setString(4, "9999999999");
            statement.setString(5, "2000-01-01");
            statement.setString(6, "Test Address");

            try {
                statement.executeUpdate();
                System.out.println("TEST FAILED: Invalid user was accepted.");

            } catch (SQLException e) {

                if (e.getMessage().contains("FOREIGN KEY constraint failed")) {
                    System.out.println(
                        "TEST PASSED: SQLite rejected the invalid user_id."
                    );
                } else {
                    System.out.println("Unexpected database error:");
                    e.printStackTrace();
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

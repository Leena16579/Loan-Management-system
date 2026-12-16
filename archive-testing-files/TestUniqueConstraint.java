package com.loanmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.loanmanagement.util.DatabaseManager;

public class TestUniqueConstraint {

    public static void main(String[] args) {

        String query = """
            INSERT INTO users (username, password_hash, role)
            VALUES (?, ?, ?)
            """;

        try (Connection connection = DatabaseManager.getConnection()) {

            connection.setAutoCommit(false);

            try (PreparedStatement statement =
                     connection.prepareStatement(query)) {

                statement.setString(1, "test_unique_user");
                statement.setString(2, "dummy_hash");
                statement.setString(3, "CUSTOMER");
                statement.executeUpdate();

                statement.setString(1, "test_unique_user");
                statement.setString(2, "another_dummy_hash");
                statement.setString(3, "CUSTOMER");

                try {
                    statement.executeUpdate();

                    System.out.println(
                        "TEST FAILED: Duplicate username was accepted."
                    );

                } catch (SQLException e) {

                    if (e.getMessage().contains("UNIQUE constraint failed")) {
                        System.out.println(
                            "TEST PASSED: Duplicate username was rejected."
                        );
                    } else {
                        System.out.println("Unexpected database error:");
                        e.printStackTrace();
                    }
                }

            } finally {
                connection.rollback();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

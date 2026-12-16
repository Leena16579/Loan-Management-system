package com.loanmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.loanmanagement.util.DatabaseManager;

public class InsertSampleUsers {

    public static void main(String[] args) {

        String query = """
            INSERT OR IGNORE INTO users
            (username, password_hash, role)
            VALUES (?, ?, ?)
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, "admin01");
            statement.setString(2, "dummy_admin_hash");
            statement.setString(3, "ADMIN");
            statement.executeUpdate();

            statement.setString(1, "customer01");
            statement.setString(2, "dummy_customer_hash");
            statement.setString(3, "CUSTOMER");
            statement.executeUpdate();

            System.out.println("Sample users inserted successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

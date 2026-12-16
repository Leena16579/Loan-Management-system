package com.loanmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.loanmanagement.util.DatabaseManager;

public class InsertSampleCustomer {

    public static void main(String[] args) {

        String findUser = """
            SELECT user_id FROM users
            WHERE username = ?
            """;

        String insertCustomer = """
            INSERT INTO customers
            (user_id, full_name, email, phone, date_of_birth, address)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (Connection connection = DatabaseManager.getConnection()) {

            int userId;

            try (PreparedStatement statement =
                     connection.prepareStatement(findUser)) {

                statement.setString(1, "customer01");

                try (ResultSet result = statement.executeQuery()) {

                    if (!result.next()) {
                        System.out.println("Customer user account not found!");
                        return;
                    }

                    userId = result.getInt("user_id");
                }
            }

            try (PreparedStatement statement =
                     connection.prepareStatement(insertCustomer)) {

                statement.setInt(1, userId);
                statement.setString(2, "Ravi Kumar");
                statement.setString(3, "ravi@example.com");
                statement.setString(4, "9876543210");
                statement.setString(5, "2003-05-15");
                statement.setString(6, "Guntur, Andhra Pradesh");

                statement.executeUpdate();

                System.out.println("Sample customer inserted successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

package com.loanmanagement.dao;

import com.loanmanagement.util.DatabaseManager;
import com.loanmanagement.util.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    public void getUserByUsername(String username) {

        String query = "SELECT * FROM users WHERE username = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, username);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    System.out.println("User Details Found!");

                    System.out.println("User ID: "
                            + result.getInt("user_id"));

                    System.out.println("Username: "
                            + result.getString("username"));

                    System.out.println("Role: "
                            + result.getString("role"));

                    System.out.println("Created At: "
                            + result.getString("created_at"));

                } else {

                    System.out.println("User not found.");
                }
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving user details:");
            e.printStackTrace();
        }
    }

public String authenticateUser(String username, String password) {

    String query = """
        SELECT password_hash, role
        FROM users
        WHERE username = ?
        """;

    try (Connection connection = DatabaseManager.getConnection();
         PreparedStatement statement =
                 connection.prepareStatement(query)) {

        statement.setString(1, username);

        try (ResultSet result = statement.executeQuery()) {

            if (result.next()) {

                String storedHash =
                    result.getString("password_hash");

                String role = result.getString("role");

                boolean validPassword =
                    PasswordUtil.verifyPassword(
                        password, storedHash
                    );

                if (validPassword) {
                    return role;
                }
            }
        }

    } catch (Exception e) {

        System.out.println("Login error: " + e.getMessage());
    }

    return null;
}


public int insertUser(
        Connection connection,
        String username,
        String passwordHash,
        String role) throws SQLException {

    String query = """
        INSERT INTO users (username, password_hash, role)
        VALUES (?, ?, ?)
        """;

    try (PreparedStatement statement =
             connection.prepareStatement(
                 query,
                 java.sql.Statement.RETURN_GENERATED_KEYS)) {

        statement.setString(1, username);
        statement.setString(2, passwordHash);
        statement.setString(3, role);

        statement.executeUpdate();

        try (ResultSet result = statement.getGeneratedKeys()) {

            if (result.next()) {
                return result.getInt(1);
            }
        }
    }

    throw new SQLException("User registration failed.");
}

}

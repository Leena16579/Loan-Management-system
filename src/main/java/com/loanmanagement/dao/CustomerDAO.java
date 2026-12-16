package com.loanmanagement.dao;

import com.loanmanagement.util.DatabaseManager;
import com.loanmanagement.model.Customer;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerDAO {

    public void getCustomerById(int customerId) {

        String query = "SELECT * FROM customers WHERE customer_id = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, customerId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    System.out.println("Customer Details Found!");

                    System.out.println("Customer ID: "
                            + result.getInt("customer_id"));

                    System.out.println("User ID: "
                            + result.getInt("user_id"));

                    System.out.println("Full Name: "
                            + result.getString("full_name"));

                    System.out.println("Email: "
                            + result.getString("email"));

                    System.out.println("Phone: "
                            + result.getString("phone"));

                    System.out.println("Date of Birth: "
                            + result.getString("date_of_birth"));

                    System.out.println("Address: "
                            + result.getString("address"));

                } else {

                    System.out.println("Customer not found.");
                }
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving customer details:");
            e.printStackTrace();
        }
    }

public void insertCustomer(
        Connection connection,
        int userId,
        String fullName,
        String email,
        String phone,
        String dateOfBirth,
        String address) throws SQLException {

    String query = """
        INSERT INTO customers
        (user_id, full_name, email, phone, date_of_birth, address)
        VALUES (?, ?, ?, ?, ?, ?)
        """;

    try (PreparedStatement statement =
             connection.prepareStatement(query)) {

        statement.setInt(1, userId);
        statement.setString(2, fullName);
        statement.setString(3, email);
        statement.setString(4, phone);
        statement.setString(5, dateOfBirth);
        statement.setString(6, address);

        statement.executeUpdate();
    }
}

public boolean registerCustomer(
        String fullName,
        String username,
        String email,
        String phone,
        String dob,
        String address,
        String password) {

    String userQuery = """
        INSERT INTO users (username, password_hash, role)
        VALUES (?, ?, 'CUSTOMER')
        """;

    String customerQuery = """
        INSERT INTO customers
        (user_id, full_name, email, phone, date_of_birth, address)
        VALUES (?, ?, ?, ?, ?, ?)
        """;

    try (Connection connection =
             DatabaseManager.getConnection()) {

        connection.setAutoCommit(false);

        try {

            String passwordHash =
                com.loanmanagement.util.PasswordUtil
                    .hashPassword(password);

            try (PreparedStatement statement =
                     connection.prepareStatement(userQuery)) {

                statement.setString(1, username);
                statement.setString(2, passwordHash);

                statement.executeUpdate();
            }

            int userId;

            try (PreparedStatement statement =
                     connection.prepareStatement(
                         "SELECT last_insert_rowid()"
                     );
                 ResultSet result = statement.executeQuery()) {

                result.next();
                userId = result.getInt(1);
            }

            try (PreparedStatement statement =
                     connection.prepareStatement(customerQuery)) {

                statement.setInt(1, userId);
                statement.setString(2, fullName);
                statement.setString(3, email);
                statement.setString(4, phone);
                statement.setString(5, dob);
                statement.setString(6, address);

                statement.executeUpdate();
            }

            connection.commit();

            return true;

        } catch (Exception e) {

            connection.rollback();

            System.out.println(
                "Registration failed: " + e.getMessage()
            );

            return false;
        }

    } catch (Exception e) {

        System.out.println(
            "Database error: " + e.getMessage()
        );

        return false;
    }
}
public Customer getCustomerByUsername(String username) {

    String query = """
        SELECT
            u.user_id,
            u.username,
            u.password_hash,
            u.role,
            u.created_at AS user_created_at,
            c.customer_id,
            c.full_name,
            c.email,
            c.phone,
            c.date_of_birth,
            c.address,
            c.created_at AS customer_created_at
        FROM users u
        JOIN customers c ON u.user_id = c.user_id
        WHERE u.username = ?
        """;

    try (Connection connection = DatabaseManager.getConnection();
         PreparedStatement statement = connection.prepareStatement(query)) {

        statement.setString(1, username);

        try (ResultSet result = statement.executeQuery()) {

            if (result.next()) {

                return new Customer(
                    result.getInt("user_id"),
                    result.getString("username"),
                    result.getString("password_hash"),
                    result.getString("role"),
                    result.getString("user_created_at"),
                    result.getInt("customer_id"),
                    result.getString("full_name"),
                    result.getString("email"),
                    result.getString("phone"),
                    result.getString("date_of_birth"),
                    result.getString("address"),
                    result.getString("customer_created_at")
                );
            }
        }

    } catch (SQLException e) {

        System.out.println("Error retrieving customer profile:");
        e.printStackTrace();
    }

    return null;
}
}

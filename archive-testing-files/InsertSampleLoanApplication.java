package com.loanmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.loanmanagement.util.DatabaseManager;

public class InsertSampleLoanApplication {

    public static void main(String[] args) {

        String findCustomer = """
            SELECT customer_id FROM customers
            WHERE email = ?
            """;

        String insertApplication = """
            INSERT INTO loan_applications
            (customer_id, loan_type, requested_amount,
             tenure_months, annual_interest_rate, purpose,
             status, moratorium_months)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection connection = DatabaseManager.getConnection()) {

            int customerId;

            try (PreparedStatement statement =
                     connection.prepareStatement(findCustomer)) {

                statement.setString(1, "ravi@example.com");

                try (ResultSet result = statement.executeQuery()) {

                    if (!result.next()) {
                        System.out.println("Customer not found!");
                        return;
                    }

                    customerId = result.getInt("customer_id");
                }
            }

            try (PreparedStatement statement =
                     connection.prepareStatement(insertApplication)) {

                statement.setInt(1, customerId);
                statement.setString(2, "HOME");
                statement.setInt(3, 1000000);
                statement.setInt(4, 120);
                statement.setDouble(5, 8.5);
                statement.setString(6, "Purchase of a house");
                statement.setString(7, "PENDING");
                statement.setInt(8, 3);

                statement.executeUpdate();

                System.out.println(
                    "Sample loan application inserted successfully!"
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

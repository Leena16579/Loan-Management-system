package com.loanmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.loanmanagement.util.DatabaseManager;

public class InsertStudentLoanApplication {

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
                statement.setString(2, "STUDENT");
                statement.setInt(3, 500000);
                statement.setInt(4, 48);
                statement.setDouble(5, 9.0);
                statement.setString(6, "Engineering education");
                statement.setString(7, "PENDING");
                statement.setInt(8, 12);

                statement.executeUpdate();

                System.out.println(
                    "Student Loan application inserted successfully!"
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

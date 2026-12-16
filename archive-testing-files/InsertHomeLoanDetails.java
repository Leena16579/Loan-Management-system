package com.loanmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.loanmanagement.util.DatabaseManager;

public class InsertHomeLoanDetails {

    public static void main(String[] args) {

        String findApplication = """
            SELECT application_id
            FROM loan_applications
            WHERE loan_type = 'HOME'
            ORDER BY application_id DESC
            LIMIT 1
            """;

        String insertDetails = """
            INSERT INTO home_loan_details
            (application_id, property_address, property_value,
             down_payment, employment_type, monthly_income)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (Connection connection = DatabaseManager.getConnection()) {

            int applicationId;

            try (PreparedStatement statement =
                     connection.prepareStatement(findApplication);
                 ResultSet result = statement.executeQuery()) {

                if (!result.next()) {
                    System.out.println("Home Loan application not found!");
                    return;
                }

                applicationId = result.getInt("application_id");
            }

            try (PreparedStatement statement =
                     connection.prepareStatement(insertDetails)) {

                statement.setInt(1, applicationId);
                statement.setString(2, "Guntur, Andhra Pradesh");
                statement.setInt(3, 1500000);
                statement.setInt(4, 500000);
                statement.setString(5, "SALARIED");
                statement.setInt(6, 50000);

                statement.executeUpdate();

                System.out.println(
                    "Home Loan details inserted successfully!"
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

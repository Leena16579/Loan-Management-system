package com.loanmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.loanmanagement.util.DatabaseManager;

public class InsertGoldLoanDetails {

    public static void main(String[] args) {

        String findApplication = """
            SELECT application_id
            FROM loan_applications
            WHERE loan_type = 'GOLD'
            ORDER BY application_id DESC
            LIMIT 1
            """;

        String insertDetails = """
            INSERT INTO gold_loan_details
            (application_id, gold_description, gross_weight_grams,
             purity, assessed_value, requested_loan_amount)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (Connection connection = DatabaseManager.getConnection()) {

            int applicationId;

            try (PreparedStatement statement =
                     connection.prepareStatement(findApplication);
                 ResultSet result = statement.executeQuery()) {

                if (!result.next()) {
                    System.out.println("Gold Loan application not found!");
                    return;
                }

                applicationId = result.getInt("application_id");
            }

            try (PreparedStatement statement =
                     connection.prepareStatement(insertDetails)) {

                statement.setInt(1, applicationId);
                statement.setString(2, "Gold necklace and bangles");
                statement.setDouble(3, 20.0);
                statement.setString(4, "22K");
                statement.setInt(5, 120000);
                statement.setInt(6, 100000);

                statement.executeUpdate();

                System.out.println(
                    "Gold Loan details inserted successfully!"
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

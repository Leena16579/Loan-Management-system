package com.loanmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.loanmanagement.util.DatabaseManager;

public class InsertAgriculturalLoanDetails {

    public static void main(String[] args) {

        String findApplication = """
            SELECT application_id
            FROM loan_applications
            WHERE loan_type = 'AGRICULTURAL'
            ORDER BY application_id DESC
            LIMIT 1
            """;

        String insertDetails = """
            INSERT INTO agricultural_loan_details
            (application_id, land_ownership, land_area,
             crop_type, farming_purpose, farming_season,
             estimated_annual_income)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection connection = DatabaseManager.getConnection()) {

            int applicationId;

            try (PreparedStatement statement =
                     connection.prepareStatement(findApplication);
                 ResultSet result = statement.executeQuery()) {

                if (!result.next()) {
                    System.out.println("Agricultural application not found!");
                    return;
                }

                applicationId = result.getInt("application_id");
            }

            try (PreparedStatement statement =
                     connection.prepareStatement(insertDetails)) {

                statement.setInt(1, applicationId);
                statement.setString(2, "OWNED");
                statement.setDouble(3, 5.0);
                statement.setString(4, "Paddy");
                statement.setString(5, "Paddy cultivation");
                statement.setString(6, "Kharif");
                statement.setInt(7, 200000);

                statement.executeUpdate();

                System.out.println(
                    "Agricultural Loan details inserted successfully!"
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

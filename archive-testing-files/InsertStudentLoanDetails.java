package com.loanmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.loanmanagement.util.DatabaseManager;

public class InsertStudentLoanDetails {

    public static void main(String[] args) {

        String findApplication = """
            SELECT application_id
            FROM loan_applications
            WHERE loan_type = 'STUDENT'
            ORDER BY application_id DESC
            LIMIT 1
            """;

        String insertDetails = """
            INSERT INTO student_loan_details
            (application_id, institution_name, course_name,
             course_duration_years, academic_year,
             tuition_fee, other_education_expenses)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection connection = DatabaseManager.getConnection()) {

            int applicationId;

            try (PreparedStatement statement =
                     connection.prepareStatement(findApplication);
                 ResultSet result = statement.executeQuery()) {

                if (!result.next()) {
                    System.out.println("Student Loan application not found!");
                    return;
                }

                applicationId = result.getInt("application_id");
            }

            try (PreparedStatement statement =
                     connection.prepareStatement(insertDetails)) {

                statement.setInt(1, applicationId);
                statement.setString(2, "ABC Engineering College");
                statement.setString(3, "B.Tech Computer Science");
                statement.setInt(4, 4);
                statement.setString(5, "2026-2027");
                statement.setInt(6, 400000);
                statement.setInt(7, 100000);

                statement.executeUpdate();

                System.out.println(
                    "Student Loan details inserted successfully!"
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

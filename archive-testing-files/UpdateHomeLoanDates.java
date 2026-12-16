
package com.loanmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.loanmanagement.util.DatabaseManager;

public class UpdateHomeLoanDates {

    public static void main(String[] args) {

        String loanQuery = """
            UPDATE loan_applications
            SET application_date = ?,
                disbursement_date = ?,
                repayment_start_date = ?,
                moratorium_months = ?
            WHERE application_id = ?
            """;

        String repaymentQuery = """
            UPDATE repayments
            SET due_date = ?,
                payment_date = ?
            WHERE application_id = ?
            AND installment_number = ?
            """;

        try (Connection connection = DatabaseManager.getConnection()) {

            connection.setAutoCommit(false);

            try {

                // Update Home Loan dates.
                try (PreparedStatement statement =
                         connection.prepareStatement(loanQuery)) {

                    
                    statement.setString(1, "2025-05-13");
                    statement.setString(2, "2025-05-13");
                    statement.setString(3, "2025-04-13");
                    statement.setInt(4, 3);
                    statement.setInt(5, 1);

                    int updated = statement.executeUpdate();

                    if (updated != 1) {
                        throw new Exception(
                            "Application ID 1 was not found!"
                        );
                    }
                }

                // Update existing installment 1.
                try (PreparedStatement statement =
                         connection.prepareStatement(repaymentQuery)) {

                    statement.setString(1, "2025-04-13");
                    statement.setString(2, "2025-04-13");
                    statement.setInt(3, 1);
                    statement.setInt(4, 1);

                    statement.executeUpdate();
                }

                // Update existing installment 2.
                try (PreparedStatement statement =
                         connection.prepareStatement(repaymentQuery)) {

                    statement.setString(4, "2025-04-13");
                    statement.setString(2, "2025-05-13");
                    statement.setInt(3, 1);
                    statement.setInt(4, 2);

                    statement.executeUpdate();
                }

                connection.commit();

                System.out.println(
                    "Home Loan dates updated successfully!"
                );

                System.out.println("Application ID: 1");
                System.out.println("Application Date: 15-12-2024");
                System.out.println("Disbursement Date: 13-01-2025");
                System.out.println("Repayment Start Date: 13-04-2025");
                System.out.println("Moratorium: 3 months");

            } catch (Exception e) {

                connection.rollback();
                throw e;
            }

        } catch (Exception e) {

            System.out.println("Error updating dates:");
            e.printStackTrace();
        }
    }
}

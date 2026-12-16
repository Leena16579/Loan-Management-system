package com.loanmanagement.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.loanmanagement.util.DatabaseManager;

public class LoanClosureService {

    public static void checkLoanClosure(int applicationId) {

        String selectQuery = """
            SELECT
                l.status,
                l.emi_amount,
                l.tenure_months,
                COUNT(r.repayment_id) AS installments_paid,
                COALESCE(SUM(r.amount_paid), 0) AS total_paid
            FROM loan_applications l
            LEFT JOIN repayments r
                ON l.application_id = r.application_id
            WHERE l.application_id = ?
            GROUP BY l.application_id
            """;

        String updateQuery = """
            UPDATE loan_applications
            SET status = 'CLOSED'
            WHERE application_id = ?
            AND status = 'APPROVED'
            """;

        try (Connection connection = DatabaseManager.getConnection()) {

            connection.setAutoCommit(false);

            try {
                long emi;
                long totalPaid;
                int tenure;
                int installmentsPaid;
                String status;

                try (PreparedStatement statement =
                         connection.prepareStatement(selectQuery)) {

                    statement.setInt(1, applicationId);

                    try (ResultSet result = statement.executeQuery()) {

                        if (!result.next()) {
                            throw new SQLException(
                                "Loan application not found!"
                            );
                        }

                        status = result.getString("status");
                        emi = result.getLong("emi_amount");
                        tenure = result.getInt("tenure_months");
                        installmentsPaid =
                            result.getInt("installments_paid");
                        totalPaid = result.getLong("total_paid");
                    }
                }

                if (!"APPROVED".equals(status)) {
                    System.out.println(
                        "Loan is not in APPROVED status."
                    );
                    connection.rollback();
                    return;
                }

                long totalScheduled = emi * tenure;

                if (installmentsPaid == tenure &&
                    totalPaid >= totalScheduled) {

                    try (PreparedStatement statement =
                             connection.prepareStatement(updateQuery)) {

                        statement.setInt(1, applicationId);
                        statement.executeUpdate();
                    }

                    connection.commit();

                    System.out.println(
                        "Loan closed successfully!"
                    );

                } else {
                    connection.rollback();

                    System.out.println(
                        "Loan cannot be closed yet."
                    );

                    System.out.println(
                        "Installments paid: " +
                        installmentsPaid + "/" + tenure
                    );

                    System.out.println(
                        "Remaining installments: " +
                        (tenure - installmentsPaid)
                    );
                }

            } catch (Exception e) {
                connection.rollback();
                throw e;
            }

        } catch (Exception e) {
            System.out.println("Loan closure check failed:");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        checkLoanClosure(1);
    }
}

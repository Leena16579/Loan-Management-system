
package com.loanmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;

import com.loanmanagement.service.RepaymentService;
import com.loanmanagement.util.DatabaseManager;

public class PrepareHomeLoanRepayments {

    public static void main(String[] args) {

        int applicationId = 1;
        long emi;

        // Read the actual EMI from the database.
        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                 "SELECT emi_amount FROM loan_applications WHERE application_id = ?"
             )) {

            statement.setInt(1, applicationId);

            try (ResultSet result = statement.executeQuery()) {

                if (!result.next()) {
                    System.out.println("Loan application not found!");
                    return;
                }

                emi = result.getLong("emi_amount");
            }

        } catch (Exception e) {
            e.printStackTrace();
            return;
        }

        System.out.println("Home Loan EMI: Rs. " + emi);

        // Check that none of the planned installments already has a record.
        int[] installments = {
            3, 4,
            9, 10, 11, 12, 13, 14,
            18, 19, 20
        };

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                 "SELECT COUNT(*) FROM repayments WHERE application_id = ? AND installment_number = ?"
             )) {

            for (int installment : installments) {

                statement.setInt(1, applicationId);
                statement.setInt(2, installment);

                try (ResultSet result = statement.executeQuery()) {

                    result.next();

                    if (result.getInt(1) > 0) {
                        System.out.println(
                            "Installment " + installment
                            + " already has a payment record."
                        );

                        System.out.println(
                            "No new payments were attempted."
                        );
                        return;
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            return;
        }

        // Prepare payments in chronological order.
        int[] paymentInstallments = {
            3, 4,
            9, 10, 11, 12, 13, 14,
            18, 19, 20
        };

        long[] paymentAmounts = {
            emi, emi,
            emi * 5, emi, emi, emi, emi, emi,
            emi * 4, emi, emi
        };

        LocalDate[] paymentDates = {
            LocalDate.of(2025, 6, 13),
            LocalDate.of(2025, 7, 13),

            LocalDate.of(2025, 12, 13),
            LocalDate.of(2026, 1, 13),
            LocalDate.of(2026, 2, 13),
            LocalDate.of(2026, 3, 13),
            LocalDate.of(2026, 4, 13),
            LocalDate.of(2026, 5, 13),

            LocalDate.of(2026, 9, 13),
            LocalDate.of(2026, 10, 13),
            LocalDate.of(2026, 11, 13)
        };

        // Record payments one by one.
        for (int i = 0; i < paymentInstallments.length; i++) {

            int installment = paymentInstallments[i];

            long amount = paymentAmounts[i];

            System.out.println(
                "\nRecording installment " + installment
            );

            String response = RepaymentService.recordPayment(
                applicationId,
                installment,
                amount,
                paymentDates[i],
                "UPI",
                "DEMO-HOME-" + installment
            );

            System.out.println(response);

            if (!response.startsWith("Repayment recorded successfully!")) {
                System.out.println(
                    "\nStopped because a payment could not be recorded."
                );
                return;
            }
        }

        System.out.println("\nHome Loan sample repayments prepared!");
    }
}

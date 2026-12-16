package com.loanmanagement.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import com.loanmanagement.util.DatabaseManager;

public class RepaymentService {

    public static String recordPayment(
            int applicationId,
            int installmentNumber,
            long amountPaid,
            LocalDate paymentDate,
            String paymentMode,
            String referenceNote) {

        String selectQuery = """
            SELECT status, emi_amount, tenure_months,
                   repayment_start_date
            FROM loan_applications
            WHERE application_id = ?
            """;

        String paymentsQuery = """
            SELECT installment_number, amount_paid
            FROM repayments
            WHERE application_id = ?
            ORDER BY payment_date ASC, repayment_id ASC
            """;

        String duplicateQuery = """
            SELECT COUNT(*)
            FROM repayments
            WHERE application_id = ?
            AND installment_number = ?
            """;

        String insertQuery = """
            INSERT INTO repayments
            (application_id, installment_number, due_date,
             amount_paid, payment_date, payment_mode, reference_note)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection connection = DatabaseManager.getConnection()) {

            connection.setAutoCommit(false);

            try {

                long emi;
                int tenure;
                String status;
                LocalDate startDate;

                // Step 1: Retrieve loan details.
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

                        String date =
                            result.getString("repayment_start_date");

                        if (date == null) {
                            throw new SQLException(
                                "Repayment start date is unavailable!"
                            );
                        }

                        startDate = LocalDate.parse(date);
                    }
                }

                // Step 2: Validate loan details.
                if (!"APPROVED".equalsIgnoreCase(status)) {
                    throw new SQLException(
                        "Only approved loans can receive payments!"
                    );
                }

                if (installmentNumber < 1 ||
                    installmentNumber > tenure) {

                    throw new SQLException(
                        "Invalid installment number!"
                    );
                }

                if (amountPaid <= 0) {
                    throw new SQLException(
                        "Payment amount must be greater than zero!"
                    );
                }

                if (paymentDate == null || paymentMode == null) {
                    throw new SQLException(
                        "Payment details are required!"
                    );
                }

                if (emi <= 0) {
                    throw new SQLException("Invalid EMI amount!");
                }

                if (!paymentMode.matches(
                        "CASH|UPI|BANK_TRANSFER|CHEQUE")) {

                    throw new SQLException("Invalid payment mode!");
                }

                LocalDate dueDate =
                    RepaymentScheduleCalculator.calculateDueDate(
                        startDate, installmentNumber
                    );

                if (paymentDate.isBefore(startDate)) {
                    throw new SQLException(
                        "Repayment period has not started!"
                    );
                }

                if (paymentDate.isBefore(dueDate)) {
                    throw new SQLException(
                        "Payment cannot be made before the due date!"
                    );
                }

                // Step 3: Check whether this installment already has a record.
                try (PreparedStatement statement =
                         connection.prepareStatement(duplicateQuery)) {

                    statement.setInt(1, applicationId);
                    statement.setInt(2, installmentNumber);

                    try (ResultSet result = statement.executeQuery()) {

                        result.next();

                        if (result.getInt(1) > 0) {
                            throw new SQLException(
                                "A payment record already exists for this installment!"
                            );
                        }
                    }
                }

                // Step 4: Calculate outstanding dues up to this installment.
                long[] remaining = new long[installmentNumber];

                for (int i = 0; i < installmentNumber; i++) {
                    remaining[i] = emi;
                }

                try (PreparedStatement statement =
                         connection.prepareStatement(paymentsQuery)) {

                    statement.setInt(1, applicationId);

                    try (ResultSet result = statement.executeQuery()) {

                        while (result.next()) {

                            int paidInstallment =
                                result.getInt("installment_number");

                            long previousAmount =
                                result.getLong("amount_paid");

                            int limit = Math.min(
                                paidInstallment, installmentNumber
                            );

                            for (int i = 0;
                                 i < limit && previousAmount > 0;
                                 i++) {

                                if (remaining[i] <= 0) {
                                    continue;
                                }

                                long allocated = Math.min(
                                    previousAmount, remaining[i]
                                );

                                remaining[i] -= allocated;
                                previousAmount -= allocated;
                            }
                        }
                    }
                }

                long outstandingAmount = 0;

                for (long amount : remaining) {
                    outstandingAmount += amount;
                }

                if (outstandingAmount <= 0) {
                    throw new SQLException(
                        "There are no outstanding dues for this installment!"
                    );
                }

                if (amountPaid != outstandingAmount) {
                    throw new SQLException(
                        "Please pay the complete outstanding amount of Rs. "
                        + outstandingAmount
                        + " up to installment "
                        + installmentNumber
                        + "."
                    );
                }

                // Step 5: Insert the payment record.
                try (PreparedStatement statement =
                         connection.prepareStatement(insertQuery)) {

                    statement.setInt(1, applicationId);
                    statement.setInt(2, installmentNumber);
                    statement.setString(3, dueDate.toString());
                    statement.setLong(4, amountPaid);
                    statement.setString(5, paymentDate.toString());
                    statement.setString(6, paymentMode);
                    statement.setString(7, referenceNote);

                    statement.executeUpdate();
                }

                connection.commit();

                return "Repayment recorded successfully!\n\n"
                     + "Application ID: " + applicationId
                     + "\nInstallment: " + installmentNumber
                     + "\nDue Date: " + dueDate
                     + "\nAmount Paid: Rs. " + amountPaid
                     + "\nPayment Mode: " + paymentMode;

            } catch (Exception e) {

                connection.rollback();
                throw e;
            }

        } catch (Exception e) {

            System.out.println(
                "Repayment failed: " + e.getMessage()
            );

            return "Repayment failed: " + e.getMessage();
        }
    }
}

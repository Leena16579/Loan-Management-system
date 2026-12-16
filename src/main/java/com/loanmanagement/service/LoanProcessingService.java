package com.loanmanagement.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

import com.loanmanagement.util.DatabaseManager;
import com.loanmanagement.dao.LoanDAO;
import com.loanmanagement.model.LoanProcessingData;

public class LoanProcessingService {

    public static String processLoan(
            int applicationId,
            LocalDate disbursementDate,
            int approvedMoratoriumMonths) {

        try {

            if (disbursementDate == null) {
                throw new SQLException("Please select a disbursement date!");
            }

            if (approvedMoratoriumMonths < 0) {
                throw new SQLException("Invalid moratorium period!");
            }

            LoanDAO loanDAO = new LoanDAO();

            LoanProcessingData data =
                    loanDAO.getLoanProcessingData(applicationId);

            if (data == null) {
                throw new SQLException("Loan application not found!");
            }

            long amount = data.getRequestedAmount();

            double interestRate = data.getAnnualInterestRate();

            int tenure = data.getTenureMonths();

            String status = data.getStatus();

            if (!"PENDING".equalsIgnoreCase(status)) {
                throw new SQLException(
                    "Only pending applications can be approved!"
                );
            }

            long emi = EmiCalculator.calculateEMI(
                    amount, interestRate, tenure
            );

            LocalDate repaymentStartDate =
                    RepaymentDateCalculator.calculateRepaymentStartDate(
                            disbursementDate,
                            approvedMoratoriumMonths
                    );

            String updateQuery = """
                UPDATE loan_applications
                SET moratorium_months = ?,
                    disbursement_date = ?,
                    repayment_start_date = ?,
                    emi_amount = ?,
                    status = 'APPROVED'
                WHERE application_id = ?
                AND UPPER(TRIM(status)) = 'PENDING'
                """;

            try (Connection connection = DatabaseManager.getConnection()) {

                connection.setAutoCommit(false);

                try (PreparedStatement statement =
                         connection.prepareStatement(updateQuery)) {

                    statement.setInt(1, approvedMoratoriumMonths);
                    statement.setString(2, disbursementDate.toString());
                    statement.setString(3, repaymentStartDate.toString());
                    statement.setLong(4, emi);
                    statement.setInt(5, applicationId);

                    int rowsUpdated = statement.executeUpdate();

                    if (rowsUpdated != 1) {
                        throw new SQLException(
                            "Application could not be approved. It may no longer be pending."
                        );
                    }

                    connection.commit();

                    String message =
                        "Loan approved successfully!\n\n" +
                        "Application ID: " + applicationId + "\n" +
                        "EMI Amount: Rs. " + emi + "\n" +
                        "Moratorium: " + approvedMoratoriumMonths + " months\n" +
                        "Disbursement Date: " + disbursementDate + "\n" +
                        "Repayment Start Date: " + repaymentStartDate;

                    System.out.println(message);

                    return message;

                } catch (Exception e) {

                    connection.rollback();

                    throw e;
                }
            }

        } catch (Exception e) {

            String message =
                "Loan processing failed: " + e.getMessage();

            System.out.println(message);

            return message;
        }
    }

    public static void main(String[] args) {

        String result = processLoan(
            1,
            LocalDate.of(2027, 1, 10),
            3
        );

        System.out.println(result);
    }
}

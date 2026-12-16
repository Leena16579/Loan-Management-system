
package com.loanmanagement.dao;

import com.loanmanagement.util.DatabaseManager;
import com.loanmanagement.model.AdminRepaymentRecord;
import com.loanmanagement.model.CustomerRepaymentRecord;
import com.loanmanagement.model.CustomerLoanBalance;
import com.loanmanagement.model.RepaymentScheduleRecord;
import com.loanmanagement.service.RepaymentScheduleCalculator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RepaymentDAO {

    public void getRepaymentsByApplicationId(int applicationId) {

        String query = "SELECT * FROM repayments WHERE application_id = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, applicationId);

            try (ResultSet result = statement.executeQuery()) {

                boolean found = false;

                while (result.next()) {

                    found = true;

                    System.out.println("Repayment ID: "
                            + result.getInt("repayment_id"));

                    System.out.println("Application ID: "
                            + result.getInt("application_id"));

                    System.out.println("Amount Paid: Rs. "
                            + result.getLong("amount_paid"));

                    System.out.println("Payment Date: "
                            + result.getString("payment_date"));

                    System.out.println("Payment Mode: "
                            + result.getString("payment_mode"));

                    System.out.println("Reference Note: "
                            + result.getString("reference_note"));

                    System.out.println("--------------------");
                }

                if (!found) {
                    System.out.println("No repayment records found.");
                }
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving repayment records:");
            e.printStackTrace();
        }
    }

    public ArrayList<AdminRepaymentRecord> getAllRepaymentsForAdmin()
            throws SQLException {

        ArrayList<AdminRepaymentRecord> records = new ArrayList<>();

        String query = """
            SELECT
                r.repayment_id,
                r.application_id,
                c.full_name,
                l.loan_type,
                r.installment_number,
                r.due_date,
                r.amount_paid,
                r.payment_date,
                r.payment_mode,
                r.reference_note
            FROM repayments r
            JOIN loan_applications l
                ON r.application_id = l.application_id
            JOIN customers c
                ON l.customer_id = c.customer_id
            ORDER BY r.payment_date DESC, r.repayment_id DESC
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(query);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                AdminRepaymentRecord record =
                    new AdminRepaymentRecord(
                        result.getInt("repayment_id"),
                        result.getInt("application_id"),
                        result.getString("full_name"),
                        result.getString("loan_type"),
                        result.getInt("installment_number"),
                        result.getString("due_date"),
                        result.getLong("amount_paid"),
                        result.getString("payment_date"),
                        result.getString("payment_mode"),
                        result.getString("reference_note")
                    );

                records.add(record);
            }
        }

        return records;
    }

    public long[] getRepaymentSummaryForAdmin() throws SQLException {

        String query = """
            SELECT
                COUNT(*) AS total_repayments,
                COALESCE(SUM(amount_paid), 0) AS total_collected,
                COUNT(DISTINCT application_id) AS loans_with_repayments,
                COALESCE(AVG(amount_paid), 0) AS average_payment
            FROM repayments
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(query);
             ResultSet result = statement.executeQuery()) {

            if (result.next()) {

                return new long[] {
                    result.getLong("total_repayments"),
                    result.getLong("total_collected"),
                    result.getLong("loans_with_repayments"),
                    result.getLong("average_payment")
                };
            }
        }

        return new long[] {0, 0, 0, 0};
    }

    public ArrayList<CustomerRepaymentRecord> getCustomerRepayments(
            String username) throws SQLException {

        ArrayList<CustomerRepaymentRecord> records = new ArrayList<>();

        String query = """
            SELECT
                r.repayment_id,
                r.application_id,
                l.loan_type,
                r.installment_number,
                r.due_date,
                r.amount_paid,
                r.payment_date,
                r.payment_mode,
                r.reference_note
            FROM repayments r
            JOIN loan_applications l
                ON r.application_id = l.application_id
            JOIN customers c
                ON l.customer_id = c.customer_id
            JOIN users u
                ON c.user_id = u.user_id
            WHERE u.username = ?
            ORDER BY r.payment_date DESC, r.repayment_id DESC
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(query)) {

            statement.setString(1, username);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    CustomerRepaymentRecord record =
                        new CustomerRepaymentRecord(
                            result.getInt("repayment_id"),
                            result.getInt("application_id"),
                            result.getString("loan_type"),
                            result.getInt("installment_number"),
                            result.getString("due_date"),
                            result.getLong("amount_paid"),
                            result.getString("payment_date"),
                            result.getString("payment_mode"),
                            result.getString("reference_note")
                        );

                    records.add(record);
                }
            }
        }

        return records;
    }

    // Calculate customer loan balances using actual installment allocation.
    public ArrayList<CustomerLoanBalance> getCustomerLoanBalances(
            String username) throws SQLException {

        ArrayList<CustomerLoanBalance> balances = new ArrayList<>();

        String query = """
            SELECT
                l.application_id,
                l.loan_type,
                l.emi_amount,
                l.tenure_months
            FROM loan_applications l
            JOIN customers c
                ON l.customer_id = c.customer_id
            JOIN users u
                ON c.user_id = u.user_id
            WHERE u.username = ?
            AND UPPER(TRIM(l.status)) = 'APPROVED'
            ORDER BY l.application_id DESC
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(query)) {

            statement.setString(1, username);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    int applicationId =
                        result.getInt("application_id");

                    String loanType =
                        result.getString("loan_type");

                    long emi =
                        result.getLong("emi_amount");

                    int tenure =
                        result.getInt("tenure_months");

                    if (emi <= 0 || tenure <= 0) {
                        continue;
                    }

                    // Initially, every installment has its full EMI outstanding.
                    long[] remaining = new long[tenure];

                    for (int i = 0; i < tenure; i++) {
                        remaining[i] = emi;
                    }

                    // Retrieve payments in chronological order.
                    String paymentQuery = """
                        SELECT installment_number, amount_paid
                        FROM repayments
                        WHERE application_id = ?
                        ORDER BY payment_date ASC, repayment_id ASC
                        """;

                    try (PreparedStatement paymentStatement =
                             connection.prepareStatement(paymentQuery)) {

                        paymentStatement.setInt(1, applicationId);

                        try (ResultSet payments =
                                 paymentStatement.executeQuery()) {

                            while (payments.next()) {

                                int installment =
                                    payments.getInt("installment_number");

                                long amount =
                                    payments.getLong("amount_paid");

                                int limit = Math.min(installment, tenure);

                                // Allocate payment to oldest outstanding installments.
                                for (int i = 0;
                                     i < limit && amount > 0;
                                     i++) {

                                    if (remaining[i] <= 0) {
                                        continue;
                                    }

                                    long allocated =
                                        Math.min(amount, remaining[i]);

                                    remaining[i] -= allocated;
                                    amount -= allocated;
                                }
                            }
                        }
                    }

                    // Calculate fully paid and remaining installments.
                    int installmentsPaid = 0;
                    int remainingInstallments = 0;

                    long remainingAmount = 0;

                    for (long amount : remaining) {

                        if (amount == 0) {
                            installmentsPaid++;
                        } else {
                            remainingInstallments++;
                            remainingAmount += amount;
                        }
                    }

                    long totalRepayment = emi * tenure;

                    long totalPaid =
                        totalRepayment - remainingAmount;

                    CustomerLoanBalance balance =
                        new CustomerLoanBalance(
                            applicationId,
                            loanType,
                            emi,
                            tenure,
                            installmentsPaid,
                            remainingInstallments,
                            totalPaid,
                            remainingAmount
                        );

                    balances.add(balance);
                }
            }
        }

        return balances;
    }

    public ArrayList<RepaymentScheduleRecord> getCustomerRepaymentSchedule(
            String username) throws SQLException {

        ArrayList<RepaymentScheduleRecord> records = new ArrayList<>();

        String query = """
            SELECT
                l.application_id,
                c.full_name,
                l.loan_type,
                l.emi_amount,
                l.tenure_months,
                l.repayment_start_date
            FROM loan_applications l
            JOIN customers c
                ON l.customer_id = c.customer_id
            JOIN users u
                ON c.user_id = u.user_id
            WHERE u.username = ?
            AND UPPER(TRIM(l.status)) = 'APPROVED'
            ORDER BY l.application_id DESC
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(query)) {

            statement.setString(1, username);

            try (ResultSet result = statement.executeQuery()) {
                records = generateSchedule(connection, result);
            }
        }

        return records;
    }

    public ArrayList<RepaymentScheduleRecord> getAllRepaymentSchedulesForAdmin()
            throws SQLException {

        ArrayList<RepaymentScheduleRecord> records = new ArrayList<>();

        String query = """
            SELECT
                l.application_id,
                c.full_name,
                l.loan_type,
                l.emi_amount,
                l.tenure_months,
                l.repayment_start_date
            FROM loan_applications l
            JOIN customers c
                ON l.customer_id = c.customer_id
            WHERE UPPER(TRIM(l.status)) = 'APPROVED'
            ORDER BY l.application_id DESC
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(query);
             ResultSet result = statement.executeQuery()) {

            records = generateSchedule(connection, result);
        }

        return records;
    }

    // Generate repayment schedule with carry-forward payment allocation.
    private ArrayList<RepaymentScheduleRecord> generateSchedule(
            Connection connection,
            ResultSet loans) throws SQLException {

        ArrayList<RepaymentScheduleRecord> records = new ArrayList<>();

        LocalDate today = LocalDate.now();

        while (loans.next()) {

            int applicationId =
                loans.getInt("application_id");

            String customerName =
                loans.getString("full_name");

            String loanType =
                loans.getString("loan_type");

            long emi =
                loans.getLong("emi_amount");

            int tenure =
                loans.getInt("tenure_months");

            String startDateText =
                loans.getString("repayment_start_date");

            if (startDateText == null || emi <= 0 || tenure <= 0) {
                continue;
            }

            LocalDate startDate = LocalDate.parse(startDateText);

            long[] remainingAmount = new long[tenure];

            String[] paymentDates = new String[tenure];

            for (int i = 0; i < tenure; i++) {
                remainingAmount[i] = emi;
            }

            String paymentQuery = """
                SELECT installment_number, amount_paid, payment_date
                FROM repayments
                WHERE application_id = ?
                ORDER BY payment_date ASC, repayment_id ASC
                """;

            try (PreparedStatement statement =
                     connection.prepareStatement(paymentQuery)) {

                statement.setInt(1, applicationId);

                try (ResultSet payments = statement.executeQuery()) {

                    while (payments.next()) {

                        int installmentNumber =
                            payments.getInt("installment_number");

                        long amount =
                            payments.getLong("amount_paid");

                        String paymentDate =
                            payments.getString("payment_date");

                        int limit = Math.min(installmentNumber, tenure);

                        for (int i = 0; i < limit && amount > 0; i++) {

                            if (remainingAmount[i] <= 0) {
                                continue;
                            }

                            long allocated =
                                Math.min(amount, remainingAmount[i]);

                            remainingAmount[i] -= allocated;
                            amount -= allocated;

                            if (remainingAmount[i] == 0) {
                                paymentDates[i] = paymentDate;
                            }
                        }
                    }
                }
            }

            // Create the final schedule records.
            for (int i = 0; i < tenure; i++) {

                LocalDate dueDate =
                    RepaymentScheduleCalculator.calculateDueDate(
                        startDate, i + 1
                    );

                String status;

                if (remainingAmount[i] == 0) {
                    status = "PAID";
                } else if (dueDate.isBefore(today)) {
                    status = "OVERDUE";
                } else if (dueDate.isEqual(today)) {
                    status = "DUE";
                } else {
                    status = "UPCOMING";
                }

                RepaymentScheduleRecord record =
                    new RepaymentScheduleRecord(
                        applicationId,
                        customerName,
                        loanType,
                        i + 1,
                        dueDate.toString(),
                        emi,
                        status,
                        paymentDates[i]
                    );

                records.add(record);
            }
        }

        return records;
    }
}

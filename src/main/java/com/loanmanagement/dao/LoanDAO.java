package com.loanmanagement.dao;

import com.loanmanagement.model.AdminLoanApplicationRecord;
import com.loanmanagement.model.Loan;
import com.loanmanagement.model.LoanProcessingData;
import com.loanmanagement.util.DatabaseManager;
import com.loanmanagement.model.LoanApplicationRecord;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class LoanDAO {
    public ArrayList<Loan> getAllLoanApplications() {

        ArrayList<Loan> loans = new ArrayList<>();

        String query = "SELECT * FROM loan_applications";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                int applicationId = result.getInt("application_id");
                int customerId = result.getInt("customer_id");
                String loanType = result.getString("loan_type");
                long requestedAmount = result.getLong("requested_amount");
                int tenureMonths = result.getInt("tenure_months");
                double interestRate = result.getDouble("annual_interest_rate");
                String purpose = result.getString("purpose");
                String applicationDate = result.getString("application_date");
                String status = result.getString("status");

                System.out.println("Application ID: " + applicationId);
                System.out.println("Customer ID: " + customerId);
                System.out.println("Loan Type: " + loanType);
                System.out.println("Requested Amount: " + requestedAmount);
                System.out.println("Tenure: " + tenureMonths + " months");
                System.out.println("Interest Rate: " + interestRate + "%");
                System.out.println("Purpose: " + purpose);
                System.out.println("Application Date: " + applicationDate);
                System.out.println("Status: " + status);

                System.out.println("-----------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving loan applications:");
            e.printStackTrace();
        }

        return loans;
    }

    public void getLoanById(int applicationId) {

        String query = "SELECT * FROM loan_applications WHERE application_id = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, applicationId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    System.out.println("Loan Application Found!");

                    System.out.println("Application ID: "
                            + result.getInt("application_id"));

                    System.out.println("Customer ID: "
                            + result.getInt("customer_id"));

                    System.out.println("Loan Type: "
                            + result.getString("loan_type"));

                    System.out.println("Loan Amount: Rs. "
                            + result.getLong("requested_amount"));

                    System.out.println("Tenure: "
                            + result.getInt("tenure_months") + " months");

                    System.out.println("Interest Rate: "
                            + result.getDouble("annual_interest_rate") + "%");

                    System.out.println("Status: "
                            + result.getString("status"));

                } else {

                    System.out.println("No loan application found with ID: "
                            + applicationId);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving loan application:");
            e.printStackTrace();
        }
    }

    public void updateLoanStatus(int applicationId, String status) {

        String query = "UPDATE loan_applications SET status = ? "
                     + "WHERE application_id = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, status);
            statement.setInt(2, applicationId);

            int rowsUpdated = statement.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Loan status updated successfully.");
            } else {
                System.out.println("Loan application not found.");
            }

        } catch (SQLException e) {
            System.out.println("Error updating loan status:");
            e.printStackTrace();
        }
    }

    public void addLoanApplication(
            int customerId,
            String loanType,
            long amount,
            int tenure,
            double interestRate,
            String purpose) {

        String query = """
            INSERT INTO loan_applications
            (customer_id, loan_type, requested_amount,
             tenure_months, annual_interest_rate, purpose)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, customerId);
            statement.setString(2, loanType);
            statement.setLong(3, amount);
            statement.setInt(4, tenure);
            statement.setDouble(5, interestRate);
            statement.setString(6, purpose);

            int rowsInserted = statement.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Loan application inserted successfully.");
            }

        } catch (SQLException e) {
            System.out.println("Error inserting loan application:");
            e.printStackTrace();
        }
    }

    public void deleteLoanApplication(int applicationId) {

        String query = "DELETE FROM loan_applications WHERE application_id = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, applicationId);

            int rowsDeleted = statement.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("Loan application deleted successfully.");
            } else {
                System.out.println("Loan application not found.");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting loan application:");
            e.printStackTrace();
        }
    }

    public void getLoansByStatus(String status) {

        String query = "SELECT * FROM loan_applications WHERE status = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, status);

            try (ResultSet result = statement.executeQuery()) {

                boolean found = false;

                while (result.next()) {

                    found = true;

                    System.out.println("Application ID: "
                            + result.getInt("application_id"));

                    System.out.println("Customer ID: "
                            + result.getInt("customer_id"));

                    System.out.println("Loan Type: "
                            + result.getString("loan_type"));

                    System.out.println("Loan Amount: Rs. "
                            + result.getLong("requested_amount"));

                    System.out.println("Status: "
                            + result.getString("status"));

                    System.out.println("--------------------");
                }

                if (!found) {
                    System.out.println("No applications found with status: "
                            + status);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving applications:");
            e.printStackTrace();
        }
    }

    public void getCompleteLoanDetails(int applicationId) {

        String query = "SELECT loan_type FROM loan_applications "
                     + "WHERE application_id = ?";

        String loanType = null;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, applicationId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    loanType = result.getString("loan_type");
                } else {
                    System.out.println("Loan application not found.");
                    return;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving loan type:");
            e.printStackTrace();
            return;
        }

        System.out.println("\nCOMMON LOAN DETAILS\n");

        getLoanById(applicationId);

        System.out.println("\nCATEGORY-SPECIFIC DETAILS\n");

        LoanDetailsDAO detailsDAO = new LoanDetailsDAO();

        switch (loanType) {

            case "HOME":
                detailsDAO.getHomeLoanDetails(applicationId);
                break;

            case "AGRICULTURAL":
                detailsDAO.getAgriculturalLoanDetails(applicationId);
                break;

            case "STUDENT":
                detailsDAO.getStudentLoanDetails(applicationId);
                break;

            case "GOLD":
                detailsDAO.getGoldLoanDetails(applicationId);
                break;

            default:
                System.out.println("Unknown loan type.");
        }
    }
    
    public LoanProcessingData getLoanProcessingData(int applicationId) {

        String query = """
            SELECT requested_amount, annual_interest_rate,
                   tenure_months, status
            FROM loan_applications
            WHERE application_id = ?
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, applicationId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    return new LoanProcessingData(
                        result.getLong("requested_amount"),
                        result.getDouble("annual_interest_rate"),
                        result.getInt("tenure_months"),
                        result.getString("status")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving loan processing data:");
            e.printStackTrace();
        }

        return null;
    }
    public int getCustomerIdByUsername(String username) {

        String query = """
            SELECT c.customer_id
            FROM users u
            JOIN customers c ON u.user_id = c.user_id
            WHERE u.username = ?
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, username);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return result.getInt("customer_id");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving customer ID:");
            e.printStackTrace();
        }

        return -1;
    }
    public int insertLoanApplication(
            Connection connection,
            String username,
            String loanType,
            long amount,
            int tenure,
            double interestRate,
            String purpose) throws SQLException {

        String customerQuery = """
            SELECT c.customer_id
            FROM users u
            JOIN customers c ON u.user_id = c.user_id
            WHERE u.username = ?
            """;

        int customerId;

        try (PreparedStatement customerStatement =
                connection.prepareStatement(customerQuery)) {

            customerStatement.setString(1, username);

            try (ResultSet result = customerStatement.executeQuery()) {

                if (!result.next()) {
                    throw new SQLException("Customer not found.");
                }

                customerId = result.getInt("customer_id");
            }
        }

        String insertQuery = """
            INSERT INTO loan_applications
            (customer_id, loan_type, requested_amount,
             tenure_months, annual_interest_rate, purpose)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (PreparedStatement statement =
                connection.prepareStatement(
                    insertQuery, Statement.RETURN_GENERATED_KEYS)) {

            statement.setInt(1, customerId);
            statement.setString(2, loanType);
            statement.setLong(3, amount);
            statement.setInt(4, tenure);
            statement.setDouble(5, interestRate);
            statement.setString(6, purpose);

            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {

                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                } else {
                    throw new SQLException(
                        "Creating loan application failed. No ID generated."
                    );
                }
            }
        }
    }
    
public ArrayList<LoanApplicationRecord> getCustomerApplications(
        String username) {

    ArrayList<LoanApplicationRecord> applications =
            new ArrayList<>();

    String query = """
        SELECT l.application_id,
               l.loan_type,
               l.requested_amount,
               l.tenure_months,
               l.annual_interest_rate,
               l.purpose,
               l.application_date,
               l.status
        FROM loan_applications l
        JOIN customers c
            ON l.customer_id = c.customer_id
        JOIN users u
            ON c.user_id = u.user_id
        WHERE u.username = ?
        ORDER BY l.application_id DESC
        """;

    try (Connection connection = DatabaseManager.getConnection();
         PreparedStatement statement =
                 connection.prepareStatement(query)) {

        statement.setString(1, username);

        try (ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                LoanApplicationRecord application =
                        new LoanApplicationRecord(
                            result.getInt("application_id"),
                            result.getString("loan_type"),
                            result.getLong("requested_amount"),
                            result.getInt("tenure_months"),
                            result.getDouble("annual_interest_rate"),
                            result.getString("purpose"),
                            result.getString("application_date"),
                            result.getString("status")
                        );

                applications.add(application);
            }
        }

    } catch (SQLException e) {

        System.out.println(
            "Error retrieving customer applications:"
        );

        e.printStackTrace();
    }

    return applications;
}

public Map<String, Object> getApplicationDetails(
        int applicationId, String username) throws SQLException {

    Map<String, Object> details = new HashMap<>();

    String query = """
        SELECT l.application_id,
               l.customer_id,
               l.loan_type,
               l.requested_amount,
               l.tenure_months,
               l.annual_interest_rate,
               l.purpose,
               l.application_date,
               l.status,
               l.decision_note,
               l.moratorium_months,
               l.disbursement_date,
               l.repayment_start_date,
               l.emi_amount
        FROM loan_applications l
        JOIN customers c ON l.customer_id = c.customer_id
        JOIN users u ON c.user_id = u.user_id
        WHERE l.application_id = ?
        AND u.username = ?
        """;

    try (Connection connection = DatabaseManager.getConnection();
         PreparedStatement statement = connection.prepareStatement(query)) {

        statement.setInt(1, applicationId);
        statement.setString(2, username);

        try (ResultSet result = statement.executeQuery()) {

            if (result.next()) {

                details.put("Application ID",
                        result.getInt("application_id"));

                details.put("Customer ID",
                        result.getInt("customer_id"));

                details.put("Loan Type",
                        result.getString("loan_type"));

                details.put("Requested Amount",
                        result.getLong("requested_amount"));

                details.put("Tenure (Months)",
                        result.getInt("tenure_months"));

                details.put("Annual Interest Rate",
                        result.getDouble("annual_interest_rate"));

                details.put("Purpose",
                        result.getString("purpose"));

                details.put("Application Date",
                        result.getString("application_date"));

                details.put("Status",
                        result.getString("status"));

                details.put("Decision Note",
                        result.getString("decision_note"));

                details.put("Moratorium (Months)",
                        result.getInt("moratorium_months"));

                details.put("Disbursement Date",
                        result.getString("disbursement_date"));

                details.put("Repayment Start Date",
                        result.getString("repayment_start_date"));

                details.put("EMI Amount",
                        result.getLong("emi_amount"));
            }
        }
    }

    return details;
}

public ArrayList<AdminLoanApplicationRecord> getAllApplicationsForAdmin()
        throws SQLException {

    ArrayList<AdminLoanApplicationRecord> applications =
            new ArrayList<>();

    String sql =
        "SELECT l.application_id, c.full_name, l.loan_type, " +
        "l.requested_amount, l.tenure_months, " +
        "l.annual_interest_rate, l.application_date, l.status " +
        "FROM loan_applications l " +
        "JOIN customers c ON l.customer_id = c.customer_id " +
        "ORDER BY l.application_id DESC";

    try (Connection connection = DatabaseManager.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql);
         ResultSet resultSet = statement.executeQuery()) {

        while (resultSet.next()) {

            AdminLoanApplicationRecord record =
                new AdminLoanApplicationRecord(
                    resultSet.getInt("application_id"),
                    resultSet.getString("full_name"),
                    resultSet.getString("loan_type"),
                    resultSet.getDouble("requested_amount"),
                    resultSet.getInt("tenure_months"),
                    resultSet.getDouble("annual_interest_rate"),
                    resultSet.getString("application_date"),
                    resultSet.getString("status")
                );

            applications.add(record);
        }
    }

    return applications;
}

public ArrayList<AdminLoanApplicationRecord> getPendingApplicationsForAdmin()
        throws SQLException {

    ArrayList<AdminLoanApplicationRecord> applications =
            new ArrayList<>();

    String sql =
        "SELECT l.application_id, c.full_name, l.loan_type, " +
        "l.requested_amount, l.tenure_months, " +
        "l.annual_interest_rate, l.application_date, l.status " +
        "FROM loan_applications l " +
        "JOIN customers c ON l.customer_id = c.customer_id " +
        "WHERE UPPER(TRIM(l.status)) = 'PENDING' " +
        "ORDER BY l.application_id DESC";

    try (Connection connection = DatabaseManager.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql);
         ResultSet resultSet = statement.executeQuery()) {

        while (resultSet.next()) {

            AdminLoanApplicationRecord record =
                new AdminLoanApplicationRecord(
                    resultSet.getInt("application_id"),
                    resultSet.getString("full_name"),
                    resultSet.getString("loan_type"),
                    resultSet.getDouble("requested_amount"),
                    resultSet.getInt("tenure_months"),
                    resultSet.getDouble("annual_interest_rate"),
                    resultSet.getString("application_date"),
                    resultSet.getString("status")
                );

            applications.add(record);
        }
    }

    return applications;
}

    // Retrieve application details for admin review
    public Map<String, Object> getApplicationDetailsForAdmin(
            int applicationId) throws SQLException {

        Map<String, Object> details = new HashMap<>();

        String query = """
            SELECT l.application_id,
                   l.customer_id,
                   c.full_name,
                   l.loan_type,
                   l.requested_amount,
                   l.tenure_months,
                   l.annual_interest_rate,
                   l.purpose,
                   l.application_date,
                   l.status,
                   l.decision_note,
                   l.moratorium_months,
                   l.disbursement_date,
                   l.repayment_start_date,
                   l.emi_amount
            FROM loan_applications l
            JOIN customers c ON l.customer_id = c.customer_id
            WHERE l.application_id = ?
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(query)) {

            statement.setInt(1, applicationId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    details.put("Application ID",
                            result.getInt("application_id"));

                    details.put("Customer ID",
                            result.getInt("customer_id"));

                    details.put("Customer Name",
                            result.getString("full_name"));

                    details.put("Loan Type",
                            result.getString("loan_type"));

                    details.put("Requested Amount",
                            result.getLong("requested_amount"));

                    details.put("Tenure (Months)",
                            result.getInt("tenure_months"));

                    details.put("Annual Interest Rate",
                            result.getDouble("annual_interest_rate"));

                    details.put("Purpose",
                            result.getString("purpose"));

                    details.put("Application Date",
                            result.getString("application_date"));

                    details.put("Status",
                            result.getString("status"));

                    details.put("Decision Note",
                            result.getString("decision_note"));

                    details.put("Moratorium (Months)",
                            result.getInt("moratorium_months"));

                    details.put("Disbursement Date",
                            result.getString("disbursement_date"));

                    details.put("Repayment Start Date",
                            result.getString("repayment_start_date"));

                    details.put("EMI Amount",
                            result.getLong("emi_amount"));
                }
            }
        }

        return details;
    }


    // Reject a pending loan application
    public boolean rejectLoanApplication(
            int applicationId,
            String decisionNote) throws SQLException {

        String query = """
            UPDATE loan_applications
            SET status = 'REJECTED',
                decision_note = ?
            WHERE application_id = ?
            AND UPPER(TRIM(status)) = 'PENDING'
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(query)) {

            statement.setString(1, decisionNote);
            statement.setInt(2, applicationId);

            int rowsUpdated = statement.executeUpdate();

            return rowsUpdated == 1;
        }
    }

}

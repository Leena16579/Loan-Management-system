package com.loanmanagement.dao;

import com.loanmanagement.util.DatabaseManager;

import java.util.HashMap;
import java.util.Map;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoanDetailsDAO {

    public void insertHomeLoanDetails(
            Connection connection,
            int applicationId,
            String propertyAddress,
            long propertyValue,
            long downPayment,
            String employmentType,
            long monthlyIncome) throws SQLException {

        String query = """
            INSERT INTO home_loan_details
            (application_id, property_address, property_value,
             down_payment, employment_type, monthly_income)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (PreparedStatement statement =
                connection.prepareStatement(query)) {

            statement.setInt(1, applicationId);
            statement.setString(2, propertyAddress);
            statement.setLong(3, propertyValue);
            statement.setLong(4, downPayment);
            statement.setString(5, employmentType);
            statement.setLong(6, monthlyIncome);

            statement.executeUpdate();
        }
    }

    public void insertAgriculturalLoanDetails(
            Connection connection,
            int applicationId,
            String landOwnership,
            double landArea,
            String cropType,
            String farmingPurpose,
            String farmingSeason,
            long estimatedAnnualIncome) throws SQLException {

        String query = """
            INSERT INTO agricultural_loan_details
            (application_id, land_ownership, land_area, crop_type,
             farming_purpose, farming_season, estimated_annual_income)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        try (PreparedStatement statement =
                connection.prepareStatement(query)) {

            statement.setInt(1, applicationId);
            statement.setString(2, landOwnership);
            statement.setDouble(3, landArea);
            statement.setString(4, cropType);
            statement.setString(5, farmingPurpose);
            statement.setString(6, farmingSeason);
            statement.setLong(7, estimatedAnnualIncome);

            statement.executeUpdate();
        }
    }

    public void insertStudentLoanDetails(
            Connection connection,
            int applicationId,
            String institutionName,
            String courseName,
            int courseDurationYears,
            String academicYear,
            long tuitionFee,
            long otherEducationExpenses) throws SQLException {

        String query = """
            INSERT INTO student_loan_details
            (application_id, institution_name, course_name,
             course_duration_years, academic_year, tuition_fee,
             other_education_expenses)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        try (PreparedStatement statement =
                connection.prepareStatement(query)) {

            statement.setInt(1, applicationId);
            statement.setString(2, institutionName);
            statement.setString(3, courseName);
            statement.setInt(4, courseDurationYears);
            statement.setString(5, academicYear);
            statement.setLong(6, tuitionFee);
            statement.setLong(7, otherEducationExpenses);

            statement.executeUpdate();
        }
    }

    public void insertGoldLoanDetails(
            Connection connection,
            int applicationId,
            String goldDescription,
            double grossWeightGrams,
            String purity,
            long assessedValue,
            long requestedLoanAmount) throws SQLException {

        String query = """
            INSERT INTO gold_loan_details
            (application_id, gold_description, gross_weight_grams,
             purity, assessed_value, requested_loan_amount)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (PreparedStatement statement =
                connection.prepareStatement(query)) {

            statement.setInt(1, applicationId);
            statement.setString(2, goldDescription);
            statement.setDouble(3, grossWeightGrams);
            statement.setString(4, purity);
            statement.setLong(5, assessedValue);
            statement.setLong(6, requestedLoanAmount);

            statement.executeUpdate();
        }
    }

    public void getHomeLoanDetails(int applicationId) {

        String query = "SELECT * FROM home_loan_details "
                     + "WHERE application_id = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, applicationId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    System.out.println("HOME LOAN DETAILS");

                    System.out.println("Application ID: "
                            + result.getInt("application_id"));

                    System.out.println("Property Address: "
                            + result.getString("property_address"));

                    System.out.println("Property Value: Rs. "
                            + result.getLong("property_value"));

                    System.out.println("Down Payment: Rs. "
                            + result.getLong("down_payment"));

                    System.out.println("Employment Type: "
                            + result.getString("employment_type"));

                    System.out.println("Monthly Income: Rs. "
                            + result.getLong("monthly_income"));

                } else {
                    System.out.println("Home loan details not found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving home loan details:");
            e.printStackTrace();
        }
    }
    public void getAgriculturalLoanDetails(int applicationId) {

        String query = "SELECT * FROM agricultural_loan_details "
                     + "WHERE application_id = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, applicationId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    System.out.println("AGRICULTURAL LOAN DETAILS");

                    System.out.println("Application ID: "
                            + result.getInt("application_id"));

                    System.out.println("Land Ownership: "
                            + result.getString("land_ownership"));

                    System.out.println("Land Area: "
                            + result.getDouble("land_area") + " acres");

                    System.out.println("Crop Type: "
                            + result.getString("crop_type"));

                    System.out.println("Farming Purpose: "
                            + result.getString("farming_purpose"));

                    System.out.println("Farming Season: "
                            + result.getString("farming_season"));

                    System.out.println("Estimated Annual Income: Rs. "
                            + result.getLong("estimated_annual_income"));

                } else {
                    System.out.println("Agricultural loan details not found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving agricultural loan details:");
            e.printStackTrace();
        }
    }
    public void getStudentLoanDetails(int applicationId) {

        String query = "SELECT * FROM student_loan_details "
                     + "WHERE application_id = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, applicationId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    System.out.println("STUDENT LOAN DETAILS");

                    System.out.println("Application ID: "
                            + result.getInt("application_id"));

                    System.out.println("Institution Name: "
                            + result.getString("institution_name"));

                    System.out.println("Course Name: "
                            + result.getString("course_name"));

                    System.out.println("Course Duration: "
                            + result.getInt("course_duration_years") + " years");

                    System.out.println("Academic Year: "
                            + result.getString("academic_year"));

                    System.out.println("Tuition Fee: Rs. "
                            + result.getLong("tuition_fee"));

                    System.out.println("Other Education Expenses: Rs. "
                            + result.getLong("other_education_expenses"));

                } else {
                    System.out.println("Student loan details not found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving student loan details:");
            e.printStackTrace();
        }
    }
    public void getGoldLoanDetails(int applicationId) {

        String query = "SELECT * FROM gold_loan_details "
                     + "WHERE application_id = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, applicationId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    System.out.println("GOLD LOAN DETAILS");

                    System.out.println("Application ID: "
                            + result.getInt("application_id"));

                    System.out.println("Gold Description: "
                            + result.getString("gold_description"));

                    System.out.println("Gross Weight: "
                            + result.getDouble("gross_weight_grams") + " grams");

                    System.out.println("Purity: "
                            + result.getString("purity"));

                    System.out.println("Assessed Value: Rs. "
                            + result.getLong("assessed_value"));

                    System.out.println("Requested Loan Amount: Rs. "
                            + result.getLong("requested_loan_amount"));

                } else {
                    System.out.println("Gold loan details not found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving gold loan details:");
            e.printStackTrace();
        }
    }

public Map<String, Object> getCategoryDetails(
        int applicationId, String loanType) throws SQLException {

    String query;

    switch (loanType) {

        case "HOME":
            query = "SELECT * FROM home_loan_details WHERE application_id = ?";
            break;

        case "AGRICULTURAL":
            query = "SELECT * FROM agricultural_loan_details WHERE application_id = ?";
            break;

        case "STUDENT":
            query = "SELECT * FROM student_loan_details WHERE application_id = ?";
            break;

        case "GOLD":
            query = "SELECT * FROM gold_loan_details WHERE application_id = ?";
            break;

        default:
            throw new SQLException("Invalid loan type.");
    }

    Map<String, Object> details = new HashMap<>();

    try (Connection connection = DatabaseManager.getConnection();
         PreparedStatement statement = connection.prepareStatement(query)) {

        statement.setInt(1, applicationId);

        try (ResultSet result = statement.executeQuery()) {

            if (result.next()) {

                switch (loanType) {

                    case "HOME":
                        details.put("Property Address",
                                result.getString("property_address"));
                        details.put("Property Value",
                                result.getLong("property_value"));
                        details.put("Down Payment",
                                result.getLong("down_payment"));
                        details.put("Employment Type",
                                result.getString("employment_type"));
                        details.put("Monthly Income",
                                result.getLong("monthly_income"));
                        break;

                    case "AGRICULTURAL":
                        details.put("Land Ownership",
                                result.getString("land_ownership"));
                        details.put("Land Area (Acres)",
                                result.getDouble("land_area"));
                        details.put("Crop Type",
                                result.getString("crop_type"));
                        details.put("Farming Purpose",
                                result.getString("farming_purpose"));
                        details.put("Farming Season",
                                result.getString("farming_season"));
                        details.put("Estimated Annual Income",
                                result.getLong("estimated_annual_income"));
                        break;

                    case "STUDENT":
                        details.put("Institution Name",
                                result.getString("institution_name"));
                        details.put("Course Name",
                                result.getString("course_name"));
                        details.put("Course Duration (Years)",
                                result.getInt("course_duration_years"));
                        details.put("Academic Year",
                                result.getString("academic_year"));
                        details.put("Tuition Fee",
                                result.getLong("tuition_fee"));
                        details.put("Other Education Expenses",
                                result.getLong("other_education_expenses"));
                        break;

                    case "GOLD":
                        details.put("Gold Description",
                                result.getString("gold_description"));
                        details.put("Gross Weight (Grams)",
                                result.getDouble("gross_weight_grams"));
                        details.put("Purity",
                                result.getString("purity"));
                        details.put("Assessed Value",
                                result.getLong("assessed_value"));
                        details.put("Requested Loan Amount",
                                result.getLong("requested_loan_amount"));
                        break;
                }
            }
        }
    }

    return details;
}

}

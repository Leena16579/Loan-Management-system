package com.loanmanagement.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {

    private static final String URL = "jdbc:sqlite:loan_management.db";

    public static Connection getConnection() throws SQLException {
        Connection connection = DriverManager.getConnection(URL);

        try (Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
        }

        return connection;
    }

    public static void createTables() {

        String[] queries = {

            """
            CREATE TABLE IF NOT EXISTS users (
                user_id INTEGER PRIMARY KEY AUTOINCREMENT,
                username TEXT NOT NULL UNIQUE,
                password_hash TEXT NOT NULL,
                role TEXT NOT NULL CHECK(role IN ('CUSTOMER', 'ADMIN')),
                created_at TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP
            )
            """,

            """
            CREATE TABLE IF NOT EXISTS customers (
                customer_id INTEGER PRIMARY KEY AUTOINCREMENT,
                user_id INTEGER NOT NULL UNIQUE,
                full_name TEXT NOT NULL,
                email TEXT NOT NULL UNIQUE,
                phone TEXT NOT NULL,
                date_of_birth TEXT NOT NULL,
                address TEXT NOT NULL,
                created_at TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (user_id) REFERENCES users(user_id)
            )
            """,

            """
            CREATE TABLE IF NOT EXISTS loan_applications (
                application_id INTEGER PRIMARY KEY AUTOINCREMENT,
                customer_id INTEGER NOT NULL,
                loan_type TEXT NOT NULL CHECK(
                    loan_type IN ('AGRICULTURAL', 'HOME', 'STUDENT', 'GOLD')
                ),
                requested_amount INTEGER NOT NULL CHECK(requested_amount > 0),
                tenure_months INTEGER NOT NULL CHECK(tenure_months > 0),
                annual_interest_rate REAL NOT NULL CHECK(annual_interest_rate >= 0),
                purpose TEXT NOT NULL,
                application_date TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP,
                status TEXT NOT NULL DEFAULT 'PENDING'
                    CHECK(status IN ('PENDING', 'APPROVED', 'REJECTED', 'CLOSED')),
                decision_note TEXT,
                moratorium_months INTEGER CHECK(moratorium_months >= 0),
                disbursement_date TEXT,
                repayment_start_date TEXT,
                emi_amount INTEGER,
                FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
            )
            """,

            """
            CREATE TABLE IF NOT EXISTS agricultural_loan_details (
                application_id INTEGER PRIMARY KEY,
                land_ownership TEXT NOT NULL CHECK(
                    land_ownership IN ('OWNED', 'LEASED')
                ),
                land_area REAL NOT NULL CHECK(land_area > 0),
                crop_type TEXT NOT NULL,
                farming_purpose TEXT NOT NULL,
                farming_season TEXT NOT NULL,
                estimated_annual_income INTEGER NOT NULL
                    CHECK(estimated_annual_income >= 0),
                FOREIGN KEY (application_id)
                    REFERENCES loan_applications(application_id)
            )
            """,

            """
            CREATE TABLE IF NOT EXISTS home_loan_details (
                application_id INTEGER PRIMARY KEY,
                property_address TEXT NOT NULL,
                property_value INTEGER NOT NULL CHECK(property_value > 0),
                down_payment INTEGER NOT NULL CHECK(down_payment >= 0),
                employment_type TEXT NOT NULL,
                monthly_income INTEGER NOT NULL CHECK(monthly_income >= 0),
                FOREIGN KEY (application_id)
                    REFERENCES loan_applications(application_id)
            )
            """,

            """
            CREATE TABLE IF NOT EXISTS student_loan_details (
                application_id INTEGER PRIMARY KEY,
                institution_name TEXT NOT NULL,
                course_name TEXT NOT NULL,
                course_duration_years INTEGER NOT NULL
                    CHECK(course_duration_years > 0),
                academic_year TEXT NOT NULL,
                tuition_fee INTEGER NOT NULL CHECK(tuition_fee >= 0),
                other_education_expenses INTEGER DEFAULT 0
                    CHECK(other_education_expenses >= 0),
                FOREIGN KEY (application_id)
                    REFERENCES loan_applications(application_id)
            )
            """,

            """
            CREATE TABLE IF NOT EXISTS gold_loan_details (
                application_id INTEGER PRIMARY KEY,
                gold_description TEXT NOT NULL,
                gross_weight_grams REAL NOT NULL CHECK(gross_weight_grams > 0),
                purity TEXT NOT NULL,
                assessed_value INTEGER NOT NULL CHECK(assessed_value > 0),
                requested_loan_amount INTEGER NOT NULL
                    CHECK(requested_loan_amount > 0),
                FOREIGN KEY (application_id)
                    REFERENCES loan_applications(application_id)
            )
            """,

            """
            CREATE TABLE IF NOT EXISTS repayments (
                repayment_id INTEGER PRIMARY KEY AUTOINCREMENT,
                application_id INTEGER NOT NULL,
                amount_paid INTEGER NOT NULL CHECK(amount_paid > 0),
                payment_date TEXT NOT NULL,
                payment_mode TEXT NOT NULL CHECK(
                    payment_mode IN ('CASH', 'UPI', 'BANK_TRANSFER', 'CHEQUE')
                ),
                reference_note TEXT,
                FOREIGN KEY (application_id)
                    REFERENCES loan_applications(application_id)
            )
            """
        };

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {

            for (String query : queries) {
                statement.executeUpdate(query);
            }

            System.out.println("All 8 database tables created successfully!");

        } catch (SQLException e) {
            System.out.println("Error creating database tables:");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        createTables();
    }
}

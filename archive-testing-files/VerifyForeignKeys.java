package com.loanmanagement;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import com.loanmanagement.util.DatabaseManager;

public class VerifyForeignKeys {

    public static void main(String[] args) {

        String[] tables = {
            "customers",
            "loan_applications",
            "agricultural_loan_details",
            "home_loan_details",
            "student_loan_details",
            "gold_loan_details",
            "repayments"
        };

        try (Connection connection = DatabaseManager.getConnection();
             Statement statement = connection.createStatement()) {

            try (ResultSet result =
                     statement.executeQuery("PRAGMA foreign_keys")) {

                if (result.next()) {
                    System.out.println(
                        "Foreign key enforcement: " +
                        (result.getInt(1) == 1 ? "ENABLED" : "DISABLED")
                    );
                }
            }

            for (String table : tables) {

                System.out.println("\nTable: " + table);
                System.out.println("--------------------------------");

                String query = "PRAGMA foreign_key_list(" + table + ")";

                try (ResultSet result = statement.executeQuery(query)) {

                    while (result.next()) {
                        System.out.println(
                            result.getString("from") +
                            " references " +
                            result.getString("table") +
                            "(" +
                            result.getString("to") +
                            ")"
                        );
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

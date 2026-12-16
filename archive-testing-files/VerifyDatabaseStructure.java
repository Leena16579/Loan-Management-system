package com.loanmanagement;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import com.loanmanagement.util.DatabaseManager;

public class VerifyDatabaseStructure {

    public static void main(String[] args) {

        String[] tables = {
            "users",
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

            for (String table : tables) {

                System.out.println("\nTable: " + table);
                System.out.println("--------------------------------");

                String query = "PRAGMA table_info(" + table + ")";

                try (ResultSet result = statement.executeQuery(query)) {

                    while (result.next()) {

                        String columnName = result.getString("name");
                        String dataType = result.getString("type");
                        int primaryKey = result.getInt("pk");

                        System.out.println(
                            columnName + " | " +
                            dataType + " | " +
                            (primaryKey == 1 ? "PRIMARY KEY" : "")
                        );
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

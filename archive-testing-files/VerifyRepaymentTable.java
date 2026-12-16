package com.loanmanagement;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import com.loanmanagement.util.DatabaseManager;

public class VerifyRepaymentTable {

    public static void main(String[] args) {

        try (Connection connection = DatabaseManager.getConnection();
             Statement statement = connection.createStatement()) {

            System.out.println("REPAYMENTS TABLE COLUMNS");
            System.out.println("------------------------");

            try (ResultSet result =
                     statement.executeQuery("PRAGMA table_info(repayments)")) {

                while (result.next()) {
                    System.out.println(
                        result.getString("name") + " | " +
                        result.getString("type")
                    );
                }
            }

            System.out.println("\nUNIQUE INDEXES");
            System.out.println("------------------------");

            try (ResultSet indexes =
                     statement.executeQuery("PRAGMA index_list(repayments)")) {

                while (indexes.next()) {

                    String indexName = indexes.getString("name");
                    int isUnique = indexes.getInt("unique");

                    System.out.println("Index: " + indexName);
                    System.out.println("Unique: " + isUnique);

                    try (Statement indexStatement =
                             connection.createStatement();
                         ResultSet columns = indexStatement.executeQuery(
                             "PRAGMA index_info('" + indexName + "')")) {

                        while (columns.next()) {
                            System.out.println(
                                "Column: " + columns.getString("name")
                            );
                        }
                    }

                    System.out.println("------------------------");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

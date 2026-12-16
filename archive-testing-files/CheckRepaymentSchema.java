
package com.loanmanagement;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import com.loanmanagement.util.DatabaseManager;

public class CheckRepaymentSchema {

    public static void main(String[] args) {

        try (Connection connection = DatabaseManager.getConnection();
             Statement statement = connection.createStatement()) {

            System.out.println("REPAYMENTS TABLE COLUMNS:");

            ResultSet columns =
                statement.executeQuery("PRAGMA table_info(repayments)");

            while (columns.next()) {
                System.out.println(
                    columns.getString("name") +
                    " - " +
                    columns.getString("type")
                );
            }

            System.out.println("\nREPAYMENTS TABLE INDEXES:");

            ResultSet indexes =
                statement.executeQuery("PRAGMA index_list(repayments)");

            while (indexes.next()) {
                System.out.println(
                    indexes.getString("name") +
                    " - Unique: " +
                    indexes.getInt("unique")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

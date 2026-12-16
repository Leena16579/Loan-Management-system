package com.loanmanagement;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import com.loanmanagement.util.DatabaseManager;

public class ViewDatabaseTables {

    public static void main(String[] args) {

        String query = "SELECT name FROM sqlite_master "
                     + "WHERE type = 'table' AND name NOT LIKE 'sqlite_%'";

        try (Connection connection = DatabaseManager.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(query)) {

            System.out.println("Tables in Loan Management Database:");

            while (result.next()) {
                System.out.println(result.getString("name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

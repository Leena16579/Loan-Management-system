package com.loanmanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SQLiteConnectionTest {

    public static void main(String[] args) {

        String url = "jdbc:sqlite:loan_management.db";

        try (Connection connection = DriverManager.getConnection(url)) {

            if (connection != null) {
            System.out.println("SQLite Database Connected Successfully!");
            }
            

        } catch (SQLException e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();

        }
    }
}

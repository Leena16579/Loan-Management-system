package com.loanmanagement.dao;

import com.loanmanagement.util.DatabaseManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DashboardDAO {

    public int[] getCustomerDashboardStats(String username) {

        int[] stats = new int[3];

        String query = """
            SELECT
                COUNT(l.application_id) AS total_applications,

                SUM(CASE
                    WHEN l.status = 'APPROVED' THEN 1
                    ELSE 0
                END) AS approved_applications,

                SUM(CASE
                    WHEN l.status = 'PENDING' THEN 1
                    ELSE 0
                END) AS pending_applications

            FROM users u

            JOIN customers c
                ON u.user_id = c.user_id

            LEFT JOIN loan_applications l
                ON c.customer_id = l.customer_id

            WHERE u.username = ?
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(query)) {

            statement.setString(1, username);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    stats[0] = result.getInt("total_applications");

                    stats[1] = result.getInt("approved_applications");

                    stats[2] = result.getInt("pending_applications");
                }

            }

        } catch (SQLException e) {

            System.out.println("Error retrieving dashboard details:");
            e.printStackTrace();
        }

        return stats;
    }
}

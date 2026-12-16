package com.loanmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.loanmanagement.util.DatabaseManager;
import com.loanmanagement.util.PasswordUtil;

public class ResetAdminPassword {

    public static void main(String[] args) {

        String username = "admin01";
        String password = "Admin@123";

        try {

            String passwordHash = PasswordUtil.hashPassword(password);

            String sql = "UPDATE users SET password_hash = ? WHERE username = ?";

            try (Connection connection = DatabaseManager.getConnection();
                 PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setString(1, passwordHash);
                statement.setString(2, username);

                int rows = statement.executeUpdate();

                if (rows > 0) {
                    System.out.println("Admin password updated successfully!");
                    System.out.println("Username: " + username);
                    System.out.println("Password: " + password);
                } else {
                    System.out.println("Admin account not found!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

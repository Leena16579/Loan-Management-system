
package com.loanmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.security.GeneralSecurityException;

import com.loanmanagement.util.DatabaseManager;
import com.loanmanagement.util.PasswordUtil;

public class ResetCustomerPassword {

    public static void main(String[] args) {

        String username = "customer01";

        // Temporary password for project testing
        String newPassword = "Customer@123";

        String query =
            "UPDATE users SET password_hash = ? WHERE username = ?";

        try {
            String hashedPassword =
                PasswordUtil.hashPassword(newPassword);

            try (Connection connection = DatabaseManager.getConnection();
                 PreparedStatement statement =
                     connection.prepareStatement(query)) {

                statement.setString(1, hashedPassword);
                statement.setString(2, username);

                int rowsUpdated = statement.executeUpdate();

                if (rowsUpdated > 0) {
                    System.out.println(
                        "Customer password updated successfully!"
                    );
                    System.out.println("Username: " + username);
                    System.out.println("Password: " + newPassword);
                } else {
                    System.out.println("Customer account not found!");
                }
            }

        } catch (SQLException | GeneralSecurityException e) {
            e.printStackTrace();
        }
    }
}

package com.loanmanagement;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import com.loanmanagement.util.DatabaseManager;

import java.sql.SQLException;

public class UpdateRepaymentsTable {

    public static void main(String[] args) {

        try (Connection connection = DatabaseManager.getConnection();
             Statement statement = connection.createStatement()) {

            connection.setAutoCommit(false);

            try {
                boolean hasInstallmentNumber = false;
                boolean hasDueDate = false;

                try (ResultSet result =
                         statement.executeQuery("PRAGMA table_info(repayments)")) {

                    while (result.next()) {
                        String columnName = result.getString("name");

                        if (columnName.equals("installment_number")) {
                            hasInstallmentNumber = true;
                        }

                        if (columnName.equals("due_date")) {
                            hasDueDate = true;
                        }
                    }
                }

                if (!hasInstallmentNumber) {
                    statement.executeUpdate(
                        "ALTER TABLE repayments " +
                        "ADD COLUMN installment_number INTEGER"
                    );
                }

                if (!hasDueDate) {
                    statement.executeUpdate(
                        "ALTER TABLE repayments " +
                        "ADD COLUMN due_date TEXT"
                    );
                }

                statement.executeUpdate("""
                    CREATE UNIQUE INDEX IF NOT EXISTS
                    unique_loan_installment
                    ON repayments(application_id, installment_number)
                    """);

                connection.commit();

                System.out.println(
                    "Repayments table updated successfully!"
                );

            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

package com.loanmanagement;

import com.loanmanagement.util.DatabaseManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CheckLoanData {

    public static void main(String[] args) {

        String sql = "SELECT application_id, status, moratorium_months, " +
                     "disbursement_date, repayment_start_date, emi_amount " +
                     "FROM loan_applications WHERE application_id = ?";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, 2);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("Application ID: " +
                        rs.getInt("application_id"));

                System.out.println("Status: " +
                        rs.getString("status"));

                System.out.println("Moratorium: " +
                        rs.getInt("moratorium_months"));

                System.out.println("Disbursement Date: " +
                        rs.getString("disbursement_date"));

                System.out.println("Repayment Start Date: " +
                        rs.getString("repayment_start_date"));

                System.out.println("EMI Amount: " +
                        rs.getDouble("emi_amount"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

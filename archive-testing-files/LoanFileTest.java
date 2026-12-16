package com.loanmanagement;

import com.loanmanagement.util.LoanFileHandler;
import java.io.IOException;

public class LoanFileTest {

    public static void main(String[] args) {

        LoanFileHandler handler = new LoanFileHandler();

        String details = "Loan Management System\n"
                + "Customer Name: Ravi Kumar\n"
                + "Loan Type: Home Loan\n"
                + "Loan Amount: Rs. 1000000\n"
                + "Loan Tenure: 120 months\n";

        try {

            handler.writeLoanDetails("loan_details.txt", details);

            System.out.println("Loan details written successfully.");

            System.out.println("\nReading loan details:");

            handler.readLoanDetails("loan_details.txt");

        } catch (IOException e) {

            System.out.println("File Error: " + e.getMessage());

        }
    }
}

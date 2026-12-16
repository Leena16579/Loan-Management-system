package com.loanmanagement.service;

public class MoratoriumCalculator {

    public static int calculateMoratorium(
            String loanType,
            long loanAmount) {

        if (loanAmount <= 0) {
            throw new IllegalArgumentException("Invalid loan amount!");
        }

        switch (loanType.toUpperCase()) {

            case "AGRICULTURAL":
                return loanAmount <= 200000 ? 6 : 9;

            case "HOME":
                return loanAmount <= 1000000 ? 3 : 6;

            case "STUDENT":
                return loanAmount <= 500000 ? 12 : 18;

            case "GOLD":
                return loanAmount <= 100000 ? 1 : 2;

            default:
                throw new IllegalArgumentException("Invalid loan type!");
        }
    }

    public static void main(String[] args) {

        String loanType = "HOME";
        long loanAmount = 1200000;

        int moratorium = calculateMoratorium(
            loanType,
            loanAmount
        );

        System.out.println("Loan Type: " + loanType);
        System.out.println("Loan Amount: Rs. " + loanAmount);
        System.out.println("Suggested Moratorium: " + moratorium + " months");
    }
}

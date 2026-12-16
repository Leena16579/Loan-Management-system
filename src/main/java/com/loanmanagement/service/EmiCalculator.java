package com.loanmanagement.service;

public class EmiCalculator {

    public static long calculateEMI(
            double principal,
            double annualInterestRate,
            int tenureMonths) {

        if (principal <= 0 || annualInterestRate < 0 || tenureMonths <= 0) {
            throw new IllegalArgumentException("Invalid loan details!");
        }

        double monthlyRate = annualInterestRate / (12 * 100);

        double emi;

        if (monthlyRate == 0) {
            emi = principal / tenureMonths;
        } else {

            double power = Math.pow(1 + monthlyRate, tenureMonths);

            emi = (principal * monthlyRate * power) / (power - 1);
        }

        return Math.round(emi);
    }

    public static void main(String[] args) {

        double principal = 1000000;
        double annualInterestRate = 8.5;
        int tenureMonths = 120;

        long emi = calculateEMI(
            principal,
            annualInterestRate,
            tenureMonths
        );

        System.out.println("Loan Amount: Rs. " + principal);
        System.out.println("Annual Interest Rate: " + annualInterestRate + "%");
        System.out.println("Tenure: " + tenureMonths + " months");
        System.out.println("Monthly EMI: Rs. " + emi);
    }
}
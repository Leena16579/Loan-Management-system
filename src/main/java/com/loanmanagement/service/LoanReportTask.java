package com.loanmanagement.service;

public class LoanReportTask implements Runnable {

    @Override
    public void run() {

        System.out.println("Loan report generation started.");

        for (int i = 1; i <= 5; i++) {

            System.out.println("Generating report... " + i);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Report generation interrupted.");
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println("Loan report generated successfully.");
    }
}

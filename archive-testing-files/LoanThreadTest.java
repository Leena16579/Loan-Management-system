package com.loanmanagement;

import com.loanmanagement.service.LoanReportTask;

public class LoanThreadTest {

    public static void main(String[] args) {

        LoanReportTask task = new LoanReportTask();

        Thread reportThread = new Thread(task);

        reportThread.start();

        System.out.println("Main thread is performing another task.");

        System.out.println("Main thread is still running.");

        try {
            reportThread.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
            Thread.currentThread().interrupt();
        }

        System.out.println("All tasks completed.");
    }
}

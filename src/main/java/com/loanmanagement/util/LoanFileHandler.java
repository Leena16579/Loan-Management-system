package com.loanmanagement.util;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class LoanFileHandler {

    public void writeLoanDetails(String fileName, String details)
            throws IOException {

        FileWriter writer = new FileWriter(fileName);

        writer.write(details);

        writer.close();
    }

    public void readLoanDetails(String fileName)
            throws IOException {

        FileReader reader = new FileReader(fileName);

        BufferedReader br = new BufferedReader(reader);

        String line;

        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
    }
}

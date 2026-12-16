package com.loanmanagement;

import com.loanmanagement.model.LoanBox;

public class GenericTest {

    public static void main(String[] args) {

        LoanBox<String> nameBox = new LoanBox<>();

        nameBox.setData("Home Loan");

        System.out.println("Loan Name: " + nameBox.getData());

        LoanBox<Integer> amountBox = new LoanBox<>();

        amountBox.setData(1000000);

        System.out.println("Loan Amount: Rs. " + amountBox.getData());

    }
}

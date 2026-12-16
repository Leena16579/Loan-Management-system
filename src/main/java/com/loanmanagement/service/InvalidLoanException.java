package com.loanmanagement.service;

public class InvalidLoanException extends Exception {

    public InvalidLoanException(String message) {
        super(message);
    }
}

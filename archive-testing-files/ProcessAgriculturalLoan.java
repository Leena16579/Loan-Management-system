package com.loanmanagement;

import java.time.LocalDate;
import com.loanmanagement.service.LoanProcessingService;

public class ProcessAgriculturalLoan {

    public static void main(String[] args) {

        LoanProcessingService.processLoan(
            2,
            LocalDate.of(2027, 1, 10),
            6
        );

    }
}

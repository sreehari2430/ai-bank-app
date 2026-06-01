package com.abc.loan_core_service.loan.controller;

import com.abc.loan_core_service.loan.repository.LoanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class HealthController {

    private final LoanRepository loanRepository;

    @GetMapping("/")
    public String health() {
        return "Loan Core Service Running";
    }

    @GetMapping("/count")
    public long count() {
        return loanRepository.count();
    }
}
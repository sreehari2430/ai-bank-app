package com.abc.loan_core_service.loan.controller;

import com.abc.loan_core_service.common.dto.ApiResponse;
import com.abc.loan_core_service.loan.dto.CreateLoanRequest;
import com.abc.loan_core_service.loan.dto.LoanResponse;
import com.abc.loan_core_service.loan.service.LoanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @PostMapping
    public ApiResponse<LoanResponse> createLoan(
            @Valid @RequestBody CreateLoanRequest request) {

        return new ApiResponse<>(
                true,
                loanService.createLoan(request),
                "Loan created successfully"
        );
    }

    @GetMapping("/{id}")
    public ApiResponse<LoanResponse> getLoan(
            @PathVariable Long id) {

        return new ApiResponse<>(
                true,
                loanService.getLoan(id),
                "Loan retrieved successfully"
        );
    }

    @GetMapping
    public ApiResponse<Page<LoanResponse>> getAllLoans(
            Pageable pageable) {

        return new ApiResponse<>(
                true,
                loanService.getAllLoans(pageable),
                "Loans retrieved successfully"
        );
    }
}
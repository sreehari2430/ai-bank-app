package com.abc.loan_core_service.loan.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreateLoanRequest(

        @NotBlank
        String applicantName,

        @Email
        String email,

        String phone,

        @NotNull
        BigDecimal requestedAmount,

        @NotNull
        Integer tenureMonths
) {
}
package com.abc.loan_core_service.loan.dto;

import java.math.BigDecimal;

public record LoanResponse(
        Long id,
        String applicationNumber,
        String applicantName,
        String email,
        String phone,
        BigDecimal requestedAmount,
        Integer tenureMonths,
        String status
) {
}
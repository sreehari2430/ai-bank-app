package com.abc.loan_core_service.loan.service;

import com.abc.loan_core_service.loan.dto.CreateLoanRequest;
import com.abc.loan_core_service.loan.dto.LoanResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface LoanService {

    LoanResponse createLoan(CreateLoanRequest request);

    LoanResponse getLoan(Long id);

    Page<LoanResponse> getAllLoans(Pageable pageable);
}
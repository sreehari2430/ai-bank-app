package com.abc.loan_core_service.loan.service;

import com.abc.loan_core_service.common.exception.ResourceNotFoundException;
import com.abc.loan_core_service.loan.dto.CreateLoanRequest;
import com.abc.loan_core_service.loan.dto.LoanResponse;
import com.abc.loan_core_service.loan.entity.LoanApplication;
import com.abc.loan_core_service.loan.entity.LoanStatus;
import com.abc.loan_core_service.loan.repository.LoanRepository;
import com.abc.loan_core_service.loan.utils.mapper.LoanMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;

    private final LoanMapper loanMapper;

    @Override
    public LoanResponse createLoan(CreateLoanRequest request) {

        LoanApplication loan = LoanApplication.builder()
                .applicationNumber("LN-" + UUID.randomUUID().toString().substring(0, 8))
                .applicantName(request.applicantName())
                .email(request.email())
                .phone(request.phone())
                .requestedAmount(request.requestedAmount())
                .tenureMonths(request.tenureMonths())
                .status(LoanStatus.DRAFT)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        LoanApplication saved = loanRepository.save(loan);

        return loanMapper.toResponse(saved);
    }

    @Override
    public LoanResponse getLoan(Long id) {

        LoanApplication loan =
                loanRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Loan not found: " + id));

        return loanMapper.toResponse(loan);
    }

    @Override
    public Page<LoanResponse> getAllLoans(Pageable pageable) {

        return loanRepository
                .findAll(pageable)
                .map(loanMapper::toResponse);
    }
}
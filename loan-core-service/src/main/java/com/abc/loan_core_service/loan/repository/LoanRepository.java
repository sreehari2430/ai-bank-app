package com.abc.loan_core_service.loan.repository;

import com.abc.loan_core_service.loan.entity.LoanApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanRepository
        extends JpaRepository<LoanApplication, Long> {
}
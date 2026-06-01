package com.abc.loan_core_service.loan.utils.mapper;

import com.abc.loan_core_service.loan.dto.LoanResponse;
import com.abc.loan_core_service.loan.entity.LoanApplication;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LoanMapper {

    @Mapping(
            target = "status",
            expression = "java(loan.getStatus().name())"
    )
    LoanResponse toResponse(LoanApplication loan);
}
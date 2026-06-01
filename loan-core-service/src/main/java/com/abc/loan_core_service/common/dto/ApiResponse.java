package com.abc.loan_core_service.common.dto;

public record ApiResponse<T> (
        boolean success,
        T data,
        String message
) {
}

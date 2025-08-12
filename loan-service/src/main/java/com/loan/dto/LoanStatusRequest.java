package com.loan.dto;

import com.loan.enums.LoanStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanStatusRequest {

    @NotNull(message = "Status is required")
    private LoanStatus status;

    private String comments;
} 
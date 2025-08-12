package com.loan.dto;

import com.loan.enums.RepaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RepaymentResponse {

    private Long repaymentId;
    private Long loanId;
    private BigDecimal amount;
    private LocalDate paymentDate;
    private RepaymentStatus status;
} 
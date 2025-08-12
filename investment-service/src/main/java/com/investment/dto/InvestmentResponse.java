package com.investment.dto;

import com.investment.enums.InvestmentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvestmentResponse {

    private Long investmentId;
    private Integer clientId;
    private Long productId;
    private BigDecimal amount;
    private LocalDate investmentDate;
    private InvestmentStatus status;
} 
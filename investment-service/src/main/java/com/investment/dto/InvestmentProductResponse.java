package com.investment.dto;

import com.investment.enums.InvestmentType;
import com.investment.enums.RiskLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvestmentProductResponse {

    private Long productId;
    private String name;
    private InvestmentType type;
    private RiskLevel riskLevel;
    private BigDecimal minimumAmount;
} 
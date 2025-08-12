package com.loan.dto;

import com.loan.enums.LoanStatus;
import com.loan.enums.LoanType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanResponse {

    private Long loanId;
    private Integer clientId;
    private LoanType loanType;
    private BigDecimal amount;
    private Integer tenure;
    private String purpose;
    private LoanStatus status;
    private LocalDate createdDate;
    private String comments;
} 
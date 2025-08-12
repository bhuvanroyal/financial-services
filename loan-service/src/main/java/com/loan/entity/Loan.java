package com.loan.entity;

import com.loan.enums.LoanStatus;
import com.loan.enums.LoanType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
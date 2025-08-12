package com.account.dto;

import com.account.enums.AccountStatus;
import com.account.enums.AccountType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountResponse {

    private Long accountId;
    private Integer clientId;
    private String accountNumber;
    private AccountType type;
    private BigDecimal balance;
    private String currency;
    private LocalDate createdDate;
    private AccountStatus status;
} 
package com.account.dto;

import com.account.enums.AccountStatus;
import com.account.enums.AccountType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountRequest {

    @NotNull(message = "Client ID is required")
    private Integer clientId;

    @NotBlank(message = "Account number is required")
    private String accountNumber;

    @NotNull(message = "Account type is required")
    private AccountType type;

    @NotNull(message = "Balance is required")
    @Positive(message = "Balance must be positive")
    private BigDecimal balance;

    @NotBlank(message = "Currency is required")
    private String currency;

    @NotNull(message = "Created date is required")
    private LocalDate createdDate;

    @NotNull(message = "Account status is required")
    private AccountStatus status;
} 
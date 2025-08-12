package com.account.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.account.enums.AccountStatus;
import com.account.enums.AccountType;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Account {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountId;

    private Integer clientId; // reference to the owner (foreign key)

    private String accountNumber; // unique account identifier

    private AccountType type; // SAVINGS,CURRENT,INVESTMENT,LOAN,FIXED_DEPOSIT

    private BigDecimal balance;

    private String currency; // e.g., "INR", "USD"

    private LocalDate createdDate;

    private AccountStatus status; // Enum: ACTIVE, BLOCKED, CLOSED


}

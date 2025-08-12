package com.loan.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.loan.dto.LoanRequest;
import com.loan.dto.LoanResponse;
import com.loan.dto.LoanStatusRequest;
import com.loan.dto.RepaymentRequest;
import com.loan.dto.RepaymentResponse;
import com.loan.service.LoanService;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService loanService;

    @Autowired
    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping
    public ResponseEntity<LoanResponse> createLoan(@Valid @RequestBody LoanRequest loanRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(loanService.createLoan(loanRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanResponse> getLoanById(@PathVariable("id") Long loanId) {
        return ResponseEntity.ok(loanService.getLoanById(loanId));
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<LoanResponse>> getLoansByClientId(@PathVariable("clientId") Integer clientId) {
        return ResponseEntity.ok(loanService.getLoansByClientId(clientId));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<LoanResponse> updateLoanStatus(@PathVariable("id") Long loanId, @Valid @RequestBody LoanStatusRequest statusRequest) {
        return ResponseEntity.ok(loanService.updateLoanStatus(loanId, statusRequest));
    }

    @PostMapping("/{id}/repayments")
    public ResponseEntity<RepaymentResponse> recordRepayment(@PathVariable("id") Long loanId, @Valid @RequestBody RepaymentRequest repaymentRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(loanService.recordRepayment(loanId, repaymentRequest));
    }
} 
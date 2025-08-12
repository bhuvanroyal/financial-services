package com.investment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.investment.dto.InvestmentRequest;
import com.investment.dto.InvestmentResponse;
import com.investment.dto.InvestmentProductResponse;
import com.investment.dto.InvestmentReturnsResponse;
import com.investment.service.InvestmentService;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/investments")
public class InvestmentController {

    private final InvestmentService investmentService;

    @Autowired
    public InvestmentController(InvestmentService investmentService) {
        this.investmentService = investmentService;
    }

    @GetMapping("/products")
    public ResponseEntity<List<InvestmentProductResponse>> getInvestmentProducts() {
        return ResponseEntity.ok(investmentService.getInvestmentProducts());
    }

    @PostMapping
    public ResponseEntity<InvestmentResponse> createInvestment(@Valid @RequestBody InvestmentRequest investmentRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(investmentService.createInvestment(investmentRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<InvestmentResponse> getInvestmentById(@PathVariable("id") Long investmentId) {
        return ResponseEntity.ok(investmentService.getInvestmentById(investmentId));
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<InvestmentResponse>> getInvestmentsByClientId(@PathVariable("clientId") Integer clientId) {
        return ResponseEntity.ok(investmentService.getInvestmentsByClientId(clientId));
    }

    @GetMapping("/{id}/returns")
    public ResponseEntity<InvestmentReturnsResponse> calculateReturns(@PathVariable("id") Long investmentId) {
        return ResponseEntity.ok(investmentService.calculateReturns(investmentId));
    }
} 
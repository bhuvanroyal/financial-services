package com.investment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.investment.dto.InvestmentRequest;
import com.investment.dto.InvestmentResponse;
import com.investment.dto.InvestmentProductResponse;
import com.investment.dto.InvestmentReturnsResponse;
import com.investment.entity.Investment;
import com.investment.entity.InvestmentProduct;
import com.investment.enums.InvestmentStatus;
import com.investment.repository.InvestmentRepository;
import com.investment.repository.InvestmentProductRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InvestmentService {

    private final InvestmentRepository investmentRepository;
    private final InvestmentProductRepository productRepository;

    @Autowired
    public InvestmentService(InvestmentRepository investmentRepository, InvestmentProductRepository productRepository) {
        this.investmentRepository = investmentRepository;
        this.productRepository = productRepository;
    }

    public List<InvestmentProductResponse> getInvestmentProducts() {
        List<InvestmentProduct> products = productRepository.findAll();
        return products.stream().map(this::mapToProductResponse).collect(Collectors.toList());
    }

    @Transactional
    public InvestmentResponse createInvestment(InvestmentRequest investmentRequest) {
        InvestmentProduct product = productRepository.findById(investmentRequest.getProductId())
                .orElseThrow(() -> new RuntimeException("Investment product not found"));
        Investment investment = new Investment();
        investment.setClientId(investmentRequest.getClientId());
        investment.setProductId(investmentRequest.getProductId());
        investment.setAmount(investmentRequest.getAmount());
        investment.setInvestmentDate(investmentRequest.getInvestmentDate());
        investment.setStatus(InvestmentStatus.ACTIVE);
        Investment savedInvestment = investmentRepository.save(investment);
        return mapToResponse(savedInvestment);
    }

    public InvestmentResponse getInvestmentById(Long investmentId) {
        Investment investment = investmentRepository.findById(investmentId)
                .orElseThrow(() -> new RuntimeException("Investment not found"));
        return mapToResponse(investment);
    }

    public List<InvestmentResponse> getInvestmentsByClientId(Integer clientId) {
        List<Investment> investments = investmentRepository.findByClientId(clientId);
        return investments.stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public InvestmentReturnsResponse calculateReturns(Long investmentId) {
        Investment investment = investmentRepository.findById(investmentId)
                .orElseThrow(() -> new RuntimeException("Investment not found"));
        BigDecimal currentValue = calculateCurrentValue(investment);
        BigDecimal returns = currentValue.subtract(investment.getAmount());
        BigDecimal returnPercentage = returns.divide(investment.getAmount(), 2, RoundingMode.HALF_UP).multiply(new BigDecimal("100"));
        return new InvestmentReturnsResponse(investmentId, investment.getAmount(), currentValue, returns, returnPercentage);
    }

    private BigDecimal calculateCurrentValue(Investment investment) {
        // Logic to calculate current value based on investment performance
        return investment.getAmount().multiply(new BigDecimal("1.1")); // Example: 10% return
    }

    private InvestmentProductResponse mapToProductResponse(InvestmentProduct product) {
        InvestmentProductResponse response = new InvestmentProductResponse();
        response.setProductId(product.getProductId());
        response.setName(product.getName());
        response.setType(product.getType());
        response.setRiskLevel(product.getRiskLevel());
        response.setMinimumAmount(product.getMinimumAmount());
        return response;
    }

    private InvestmentResponse mapToResponse(Investment investment) {
        InvestmentResponse response = new InvestmentResponse();
        response.setInvestmentId(investment.getInvestmentId());
        response.setClientId(investment.getClientId());
        response.setProductId(investment.getProductId());
        response.setAmount(investment.getAmount());
        response.setInvestmentDate(investment.getInvestmentDate());
        response.setStatus(investment.getStatus());
        response.setCurrentValue(calculateCurrentValue(investment));
        return response;
    }
} 
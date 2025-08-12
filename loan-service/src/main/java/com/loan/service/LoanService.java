package com.loan.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.loan.dto.LoanRequest;
import com.loan.dto.LoanResponse;
import com.loan.dto.LoanStatusRequest;
import com.loan.dto.RepaymentRequest;
import com.loan.dto.RepaymentResponse;
import com.loan.entity.Loan;
import com.loan.entity.Repayment;
import com.loan.enums.LoanStatus;
import com.loan.enums.RepaymentStatus;
import com.loan.repository.LoanRepository;
import com.loan.repository.RepaymentRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final RepaymentRepository repaymentRepository;

    @Autowired
    public LoanService(LoanRepository loanRepository, RepaymentRepository repaymentRepository) {
        this.loanRepository = loanRepository;
        this.repaymentRepository = repaymentRepository;
    }

    @Transactional
    public LoanResponse createLoan(LoanRequest loanRequest) {
        Loan loan = new Loan();
        loan.setClientId(loanRequest.getClientId());
        loan.setLoanType(loanRequest.getLoanType());
        loan.setAmount(loanRequest.getAmount());
        loan.setTenure(loanRequest.getTenure());
        loan.setPurpose(loanRequest.getPurpose());
        loan.setStatus(LoanStatus.PENDING);
        loan.setCreatedDate(LocalDate.now());
        Loan savedLoan = loanRepository.save(loan);
        return mapToResponse(savedLoan);
    }

    public LoanResponse getLoanById(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
        return mapToResponse(loan);
    }

    public List<LoanResponse> getLoansByClientId(Integer clientId) {
        List<Loan> loans = loanRepository.findByClientId(clientId);
        return loans.stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    @Transactional
    public LoanResponse updateLoanStatus(Long loanId, LoanStatusRequest statusRequest) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
        loan.setStatus(statusRequest.getStatus());
        loan.setComments(statusRequest.getComments());
        Loan updatedLoan = loanRepository.save(loan);
        return mapToResponse(updatedLoan);
    }

    @Transactional
    public RepaymentResponse recordRepayment(Long loanId, RepaymentRequest repaymentRequest) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
        Repayment repayment = new Repayment();
        repayment.setLoanId(loanId);
        repayment.setAmount(repaymentRequest.getAmount());
        repayment.setPaymentDate(repaymentRequest.getPaymentDate());
        repayment.setStatus(RepaymentStatus.PAID);
        Repayment savedRepayment = repaymentRepository.save(repayment);
        return mapToRepaymentResponse(savedRepayment);
    }

    private LoanResponse mapToResponse(Loan loan) {
        LoanResponse response = new LoanResponse();
        response.setLoanId(loan.getLoanId());
        response.setClientId(loan.getClientId());
        response.setLoanType(loan.getLoanType());
        response.setAmount(loan.getAmount());
        response.setTenure(loan.getTenure());
        response.setPurpose(loan.getPurpose());
        response.setStatus(loan.getStatus());
        response.setCreatedDate(loan.getCreatedDate());
        return response;
    }

    private RepaymentResponse mapToRepaymentResponse(Repayment repayment) {
        RepaymentResponse response = new RepaymentResponse();
        response.setRepaymentId(repayment.getRepaymentId());
        response.setLoanId(repayment.getLoanId());
        response.setAmount(repayment.getAmount());
        response.setPaymentDate(repayment.getPaymentDate());
        response.setStatus(repayment.getStatus());
        return response;
    }
} 
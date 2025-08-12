package com.account.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.account.dto.AccountRequest;
import com.account.dto.AccountResponse;
import com.account.entity.Account;
import com.account.repository.AccountRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountService {

	private final AccountRepository accountRepository;

	@Autowired
	public AccountService(AccountRepository accountRepository) {
		this.accountRepository = accountRepository;
	}

	@Transactional
	public AccountResponse createAccount(AccountRequest accountRequest) {
		Account account = new Account();
		account.setClientId(accountRequest.getClientId());
		account.setAccountNumber(accountRequest.getAccountNumber());
		account.setType(accountRequest.getType());
		account.setBalance(accountRequest.getBalance());
		account.setCurrency(accountRequest.getCurrency());
		account.setCreatedDate(accountRequest.getCreatedDate());
		account.setStatus(accountRequest.getStatus());
		Account savedAccount = accountRepository.save(account);
		return mapToResponse(savedAccount);
	}

	public AccountResponse getAccountById(Long accountId) {
		Account account = accountRepository.findById(accountId)
				.orElseThrow(() -> new RuntimeException("Account not found"));
		return mapToResponse(account);
	}

//	public List<AccountResponse> getAccountsByClientId(Integer clientId) {
//		List<Account> accounts = accountRepository.findByClientId(clientId);
//		return accounts.stream().map(this::mapToResponse).collect(Collectors.toList());
//	}

	@Transactional
	public AccountResponse updateAccount(Long accountId, AccountRequest accountRequest) {
		Account account = accountRepository.findById(accountId)
				.orElseThrow(() -> new RuntimeException("Account not found"));
		account.setClientId(accountRequest.getClientId());
		account.setAccountNumber(accountRequest.getAccountNumber());
		account.setType(accountRequest.getType());
		account.setBalance(accountRequest.getBalance());
		account.setCurrency(accountRequest.getCurrency());
		account.setCreatedDate(accountRequest.getCreatedDate());
		account.setStatus(accountRequest.getStatus());
		Account updatedAccount = accountRepository.save(account);
		return mapToResponse(updatedAccount);
	}

	@Transactional
	public String deleteAccount(Long accountId) {
		Account account = accountRepository.findById(accountId)
				.orElseThrow(() -> new RuntimeException("Account not found"));
		accountRepository.delete(account);
		return "Account deleted successfully";
	}

	private AccountResponse mapToResponse(Account account) {
		AccountResponse response = new AccountResponse();
		response.setAccountId(account.getAccountId());
		response.setClientId(account.getClientId());
		response.setAccountNumber(account.getAccountNumber());
		response.setType(account.getType());
		response.setBalance(account.getBalance());
		response.setCurrency(account.getCurrency());
		response.setCreatedDate(account.getCreatedDate());
		response.setStatus(account.getStatus());
		return response;
	}
}

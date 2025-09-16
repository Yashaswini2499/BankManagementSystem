package com.yashu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yashu.entity.Account;
import com.yashu.repo.AccountRepository;
@Service
public class AccountServiceImpl implements AccountService {

	@Autowired
	AccountRepository repo;

	@Override
	public Account createAccount(Account account) {
	    Account account_saved = repo.save(account);
	    return account_saved;
	}

	@Override
	public Account getAccountDetailsByAccountNumber (Long accountNumber) {
	    Optional<Account> account = repo.findById(accountNumber);
	    if(account.isEmpty()) {
	        throw new RuntimeException("Account is not present ");
	    }
	    Account account_found=account.get();
	    return account_found;
	}

	@Override
	public List<Account> getAllAccountDetails() {
	    List<Account> listOfAccounts = repo.findAll();
	    return listOfAccounts;
	}

	@Override
	public Account depositAmount(Long accountNumber, Double amount) {
	    Optional<Account> account = repo.findById(accountNumber);
	    if(account.isEmpty()) {
	        throw new RuntimeException("Account is not present");
	    }
	    Account accountPresent = account.get();
	    Double totalBalance = accountPresent.getAccount_balance() + amount;
	    accountPresent.setAccount_balance(totalBalance);
	    repo.save(accountPresent);
	    return accountPresent;
	}

	@Override
	public Account withdrwaAmount(Long accountNumber, Double amount) {
	    Optional<Account> account = repo.findById(accountNumber);
	    if (account.isEmpty()) {
	        throw new RuntimeException("Account is not present");
	    }

	    Account accountPresent = account.get();

	    // Check if sufficient balance exists
	    if (accountPresent.getAccount_balance() < amount) {
	        throw new RuntimeException("Insufficient balance");
	    }

	    // Deduct amount
	    double newBalance = accountPresent.getAccount_balance() - amount;
	    accountPresent.setAccount_balance(newBalance);

	    return repo.save(accountPresent);
	}

	@Override
	public void closeAccount (Long accountNumber) {
	    getAccountDetailsByAccountNumber(accountNumber);
	    repo.deleteById(accountNumber);
	}
}

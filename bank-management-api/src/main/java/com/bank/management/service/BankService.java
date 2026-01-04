package com.bank.management.service;

import com.bank.management.exception.InsufficientBalanceException;
import com.bank.management.model.Account;
import com.bank.management.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BankService {

    private final AccountRepository repository;

    public BankService(AccountRepository repository) {
        this.repository = repository;
    }

    // Create new account
    public Account createAccount(Account account) {
        return repository.save(account);
    }

    // Deposit money
    public Account deposit(Long accountId, double amount) {
        Account account = repository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        account.setBalance(account.getBalance() + amount);
        return repository.save(account);
    }

    // Withdraw money
    public Account withdraw(Long accountId, double amount) {
        Account account = repository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (account.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);
        return repository.save(account);
    }

    // Get balance
    public double getBalance(Long accountId) {
        return repository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"))
                .getBalance();
    }
}


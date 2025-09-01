package com.bankmanagement.service;

import com.bankmanagement.entity.Account;
import com.bankmanagement.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AccountService {
    
    @Autowired
    private AccountRepository accountRepository;

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public Optional<Account> getAccountById(Long id) {
        return accountRepository.findById(id);
    }

    public Account createAccount(Account account) {
        // Validate unique name and IBAN
        if (accountRepository.existsByName(account.getName())) {
            throw new IllegalArgumentException("Account with name '" + account.getName() + "' already exists");
        }
        if (accountRepository.existsByIban(account.getIban())) {
            throw new IllegalArgumentException("Account with IBAN '" + account.getIban() + "' already exists");
        }
        return accountRepository.save(account);
    }

    public Account updateAccount(Long id, Account accountDetails) {
        Account account = accountRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Account not found with id: " + id));

        // Check for unique name and IBAN (excluding current account)
        if (!account.getName().equals(accountDetails.getName()) && 
            accountRepository.existsByName(accountDetails.getName())) {
            throw new IllegalArgumentException("Account with name '" + accountDetails.getName() + "' already exists");
        }
        if (!account.getIban().equals(accountDetails.getIban()) && 
            accountRepository.existsByIban(accountDetails.getIban())) {
            throw new IllegalArgumentException("Account with IBAN '" + accountDetails.getIban() + "' already exists");
        }

        account.setName(accountDetails.getName());
        account.setIban(accountDetails.getIban());
        account.setAvailableAmount(accountDetails.getAvailableAmount());
        
        return accountRepository.save(account);
    }

    public Account freezeAccount(Long id) {
        Account account = accountRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Account not found with id: " + id));
        
        account.setStatus(Account.AccountStatus.FROZEN);
        return accountRepository.save(account);
    }

    public Account unfreezeAccount(Long id) {
        Account account = accountRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Account not found with id: " + id));
        
        account.setStatus(Account.AccountStatus.ACTIVE);
        return accountRepository.save(account);
    }

    public void deleteAccount(Long id) {
        if (!accountRepository.existsById(id)) {
            throw new IllegalArgumentException("Account not found with id: " + id);
        }
        accountRepository.deleteById(id);
    }
}

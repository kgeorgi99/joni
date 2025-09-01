package com.bankmanagement.service;

import com.bankmanagement.entity.Account;
import com.bankmanagement.entity.Transfer;
import com.bankmanagement.repository.AccountRepository;
import com.bankmanagement.repository.TransferRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TransferService {
    
    @Autowired
    private TransferRepository transferRepository;
    
    @Autowired
    private AccountRepository accountRepository;

    public List<Transfer> getAllTransfersByAccountId(Long accountId) {
        return transferRepository.findAllTransfersByAccountId(accountId);
    }

    public Optional<Transfer> getTransferById(Long id) {
        return transferRepository.findById(id);
    }

    public Transfer createTransfer(Long fromAccountId, Long toAccountId, BigDecimal amount) {
        // Validate accounts exist
        Account fromAccount = accountRepository.findById(fromAccountId)
            .orElseThrow(() -> new IllegalArgumentException("Source account not found with id: " + fromAccountId));
        
        Account toAccount = accountRepository.findById(toAccountId)
            .orElseThrow(() -> new IllegalArgumentException("Destination account not found with id: " + toAccountId));

        // Validate accounts are active
        if (fromAccount.getStatus() == Account.AccountStatus.FROZEN) {
            throw new IllegalArgumentException("Source account is frozen");
        }
        if (toAccount.getStatus() == Account.AccountStatus.FROZEN) {
            throw new IllegalArgumentException("Destination account is frozen");
        }

        // Validate sufficient funds
        if (fromAccount.getAvailableAmount().compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient funds in source account");
        }

        // Validate amount is positive
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }

        // Create debit transfer for source account
        Transfer debitTransfer = new Transfer(fromAccountId, toAccountId, Transfer.TransferType.DEBIT, amount);
        
        // Create credit transfer for destination account
        Transfer creditTransfer = new Transfer(toAccountId, fromAccountId, Transfer.TransferType.CREDIT, amount);

        // Update account balances
        fromAccount.setAvailableAmount(fromAccount.getAvailableAmount().subtract(amount));
        toAccount.setAvailableAmount(toAccount.getAvailableAmount().add(amount));

        // Save transfers and updated accounts
        transferRepository.save(debitTransfer);
        transferRepository.save(creditTransfer);
        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        return debitTransfer; // Return the debit transfer as the main transfer record
    }

    public List<Transfer> getAllTransfers() {
        return transferRepository.findAll();
    }
}

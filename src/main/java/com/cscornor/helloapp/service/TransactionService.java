package com.cscornor.helloapp.service;

import com.cscornor.helloapp.model.Transaction;
import com.cscornor.helloapp.repository.TransactionRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository repository;

    public TransactionService(TransactionRepository repository){
        this.repository = repository;
    }

    // Save transaction with validation
    public Transaction save(Transaction transaction){

        // Check positive amount
        if(transaction.getAmount() <= 0){
            throw new RuntimeException("Amount must be positive");
        }

        // Calculate wallet balance
        double balance = repository.findAll()
                .stream()
                .filter(t -> t.getWalletId().equals(transaction.getWalletId()))
                .mapToDouble(t ->
                        t.getTransactionType().equals("Credit")
                                ? t.getAmount()
                                : -t.getAmount())
                .sum();

        // Prevent debit if insufficient balance
        if(transaction.getTransactionType().equals("Debit")
                && transaction.getAmount() > balance){

            throw new RuntimeException("Insufficient Balance");
        }

        return repository.save(transaction);
    }

    // Get all transactions
    public List<Transaction> getAll(){
        return repository.findAll();
    }
}
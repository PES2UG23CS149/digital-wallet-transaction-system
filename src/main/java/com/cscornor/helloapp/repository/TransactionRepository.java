package com.cscornor.helloapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cscornor.helloapp.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

}
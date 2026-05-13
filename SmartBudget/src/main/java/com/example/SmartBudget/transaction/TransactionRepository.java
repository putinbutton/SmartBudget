package com.example.SmartBudget.transaction;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByTransactionDateBetween(LocalDate startDate, LocalDate endDate);

    List<Transaction> findByTypeAndTransactionDateBetween(
            TransactionType type,
            LocalDate startDate,
            LocalDate endDate
    );
}

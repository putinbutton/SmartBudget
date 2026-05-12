package com.example.SmartBudget.transaction;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateTransactionRequest(
        @NotNull TransactionType type,
        @NotNull @Positive BigDecimal amount,
        @Size(max = 255) String description,
        @NotNull LocalDate transactionDate,
        @NotNull Long categoryId
        ) {
}

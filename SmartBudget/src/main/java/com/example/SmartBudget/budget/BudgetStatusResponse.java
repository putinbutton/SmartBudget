package com.example.SmartBudget.budget;

import java.math.BigDecimal;

public record BudgetStatusResponse(
        Long categoryId,
        String categoryName,
        int year,
        int month,
        BigDecimal limitAmount,
        BigDecimal spendAmount,
        BigDecimal remainingAmount,
        boolean exceeded
) {
}

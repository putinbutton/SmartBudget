package com.example.SmartBudget.budget;

import java.math.BigDecimal;

public record BudgetResponse(
        Long id,
        Long categoryId,
        String categoryName,
        int year,
        int month,
        BigDecimal limitAmount
) {
}

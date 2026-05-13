package com.example.SmartBudget.budget;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record CreateBudgetRequest(
        @NotNull Long categoryId,
        @Min(2000) int year,
        @Min(1) @Max(12) int month,
        @NotNull @Positive BigDecimal limitAmount
        ) {
}

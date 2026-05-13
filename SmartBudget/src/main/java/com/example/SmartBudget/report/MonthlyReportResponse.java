package com.example.SmartBudget.report;

import java.math.BigDecimal;

public record MonthlyReportResponse(
        int year,
        int month,
        BigDecimal income,
        BigDecimal expenses,
        BigDecimal balance
) {
}

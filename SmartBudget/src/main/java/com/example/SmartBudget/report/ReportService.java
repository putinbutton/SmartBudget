package com.example.SmartBudget.report;

import com.example.SmartBudget.transaction.Transaction;
import com.example.SmartBudget.transaction.TransactionRepository;
import com.example.SmartBudget.transaction.TransactionType;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
public class ReportService {

    private final TransactionRepository transactionRepository;

    public ReportService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public MonthlyReportResponse getMonthlyReport(int year, int month) {
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();

        List<Transaction> transactions = transactionRepository.findByTransactionDateBetween(startDate, endDate);

        BigDecimal income = sumByType(transactions, TransactionType.INCOME);
        BigDecimal expenses = sumByType(transactions, TransactionType.EXPENSE);
        BigDecimal balance = income.subtract(expenses);

        return new MonthlyReportResponse(year, month, income, expenses, balance);
    }

    private BigDecimal sumByType(List<Transaction> transactions, TransactionType type) {
        return transactions.stream()
                .filter(transaction -> transaction.getType() == type)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}

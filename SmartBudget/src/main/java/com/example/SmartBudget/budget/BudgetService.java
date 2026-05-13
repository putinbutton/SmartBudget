package com.example.SmartBudget.budget;

import com.example.SmartBudget.category.Category;
import com.example.SmartBudget.category.CategoryRepository;
import com.example.SmartBudget.transaction.Transaction;
import com.example.SmartBudget.transaction.TransactionRepository;
import com.example.SmartBudget.transaction.TransactionResponse;
import com.example.SmartBudget.transaction.TransactionType;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
public class BudgetService {

    private final BudgetRepository budgetRepository;
    private final CategoryRepository categoryRepository;
    private final TransactionRepository transactionRepository;

    public BudgetService(BudgetRepository budgetRepository, CategoryRepository categoryRepository, TransactionRepository transactionRepository) {
        this.budgetRepository = budgetRepository;
        this.categoryRepository = categoryRepository;
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public BudgetResponse create(CreateBudgetRequest request) {
        Category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        if(budgetRepository.existsByCategoryIdAndYearAndMonth(
                request.categoryId(),
                request.year(),
                request.month()
        )) {
            throw new RuntimeException("Budget already exists for this category and month");
        }
        Budget budget = new Budget(
                category,
                request.year(),
                request.month(),
                request.limitAmount(),
                Instant.now()
        );

        Budget savedBudget = budgetRepository.save(budget);

        return toResponse(savedBudget);
    }

    public List<BudgetStatusResponse> getStatus(int year, int month) {
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();

        List<Budget> budgets = budgetRepository.findByYearAndMonth(year, month);

        List<Transaction> expenses = transactionRepository.findByTypeAndTransactionDateBetween(TransactionType.EXPENSE, startDate, endDate);

        return budgets.stream()
                .map(budget -> toStatusResponse(budget, expenses))
                .toList();
    }

    public List<BudgetResponse> findAll() {
        return budgetRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private BudgetResponse toResponse(Budget budget) {
        return new BudgetResponse(
                budget.getId(),
                budget.getCategory().getId(),
                budget.getCategory().getName(),
                budget.getYear(),
                budget.getMonth(),
                budget.getLimitAmount()
        );
    }

    private BudgetStatusResponse toStatusResponse(Budget budget, List<Transaction> expenses) {
        BigDecimal spentAmount = expenses.stream()
                .filter((transaction -> transaction.getCategory().getId().equals(budget.getCategory().getId())))
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal remainingAmount = budget.getLimitAmount().subtract(spentAmount);
        boolean exceeded = spentAmount.compareTo(budget.getLimitAmount()) > 0;

        return new BudgetStatusResponse(
                budget.getCategory().getId(),
                budget.getCategory().getName(),
                budget.getYear(),
                budget.getMonth(),
                budget.getLimitAmount(),
                spentAmount,
                remainingAmount,
                exceeded
        );
    }


}

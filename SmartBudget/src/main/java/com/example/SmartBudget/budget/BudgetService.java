package com.example.SmartBudget.budget;

import com.example.SmartBudget.category.Category;
import com.example.SmartBudget.category.CategoryRepository;
import com.example.SmartBudget.transaction.TransactionResponse;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class BudgetService {

    private final BudgetRepository budgetRepository;
    private final CategoryRepository categoryRepository;

    public BudgetService(BudgetRepository budgetRepository, CategoryRepository categoryRepository) {
        this.budgetRepository = budgetRepository;
        this.categoryRepository = categoryRepository;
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
}

package com.example.SmartBudget.budget;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BudgetRepository extends JpaRepository<Budget, Long> {
    boolean existsByCategoryIdAndYearAndMonth(Long categoryId, int year, int month);
}

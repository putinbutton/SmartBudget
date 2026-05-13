package com.example.SmartBudget.budget;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BudgetRepository extends JpaRepository<Budget, Long> {

    boolean existsByCategoryIdAndYearAndMonth(Long categoryId, int year, int month);

    List<Budget> findByYearAndMonth(int year, int month);

}

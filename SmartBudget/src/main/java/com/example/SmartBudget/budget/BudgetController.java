package com.example.SmartBudget.budget;

import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budgets")
public class BudgetController {

    private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    @PostMapping
    public ResponseEntity<BudgetResponse> create(@Valid @RequestBody CreateBudgetRequest request) {
        BudgetResponse response = budgetService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<BudgetResponse>> findAll() {return ResponseEntity.ok(budgetService.findAll()); }

    @GetMapping("/status")
    public ResponseEntity<List<BudgetStatusResponse>> getStatus (@RequestParam int year, @RequestParam int month) {
        return ResponseEntity.ok(budgetService.getStatus(year, month));
    }
}

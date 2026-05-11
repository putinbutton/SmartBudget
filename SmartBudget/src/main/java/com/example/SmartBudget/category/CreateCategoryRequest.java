package com.example.SmartBudget.category;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jdk.jfr.Name;

public record CreateCategoryRequest(
        @NotBlank String name
) {
}

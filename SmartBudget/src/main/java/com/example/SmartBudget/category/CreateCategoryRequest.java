package com.example.SmartBudget.category;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jdk.jfr.Name;

public record CreateCategoryRequest(
        @NotBlank @Size(max = 80) String name
) {
}

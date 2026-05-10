package com.example.SmartBudget.auth;

public record RegisterResponse(
        Long id,
        String email,
        String firstName) {
}

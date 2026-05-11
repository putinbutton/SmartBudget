package com.example.SmartBudget.user;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "app_users")
@NoArgsConstructor (access = AccessLevel.PROTECTED)
@Getter
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String email;
    private String passwordHash;
    private String firstName;
    private Instant createdAt;

    public AppUser(@NonNull String email, @NonNull String passwordHash, @NonNull String firstName, Instant createdAt) {
        this.email = email;
        this.passwordHash = passwordHash;
        this.firstName = firstName;
        this.createdAt = Instant.now();
    }
}

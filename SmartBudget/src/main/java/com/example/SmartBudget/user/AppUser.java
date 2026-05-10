package com.example.SmartBudget.user;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "app_users")
@NoArgsConstructor (access = AccessLevel.PROTECTED)
@RequiredArgsConstructor
@Getter
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NonNull
    private String email;
    @NonNull
    private String passwordHash;
    @NonNull
    private String firstName;
    private Instant createdAt;

}

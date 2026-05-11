package com.example.SmartBudget.auth;

import com.example.SmartBudget.user.AppUser;
import com.example.SmartBudget.user.AppUserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Locale;


@Service
public class AuthService {
    AppUserRepository userRepository;
    PasswordEncoder passwordEncoder;

    public AuthService(AppUserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public RegisterResponse register(RegisterRequest request) {
        String email = request.email().toLowerCase();

        if(userRepository.existsByEmail(email)){
            throw new RuntimeException("Email already exists");
        }

        String hashedPassword = passwordEncoder.encode(request.password());

        AppUser user = new AppUser(email, hashedPassword, request.firstName().trim(), Instant.now());

        AppUser savedUser = userRepository.save(user);

        return new RegisterResponse(
                savedUser.getId(),
                savedUser.getEmail(),
                savedUser.getFirstName());
    }

    public LoginResponse login(LoginRequest request) {
        String email = request.email().trim().toLowerCase(Locale.ROOT);

        AppUser user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if(!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid email or password");
        }
        return new LoginResponse("Login successful");
    }
}

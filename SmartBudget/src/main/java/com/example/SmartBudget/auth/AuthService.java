package com.example.SmartBudget.auth;

import com.example.SmartBudget.user.AppUser;
import com.example.SmartBudget.user.AppUserRepository;
import jakarta.transaction.Transactional;
import lombok.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
@Value
public class AuthService {
    AppUserRepository userRepository;
    PasswordEncoder passwordEncoder;

    @Transactional
    public RegisterResponse register(RegisterRequest request) {
        String email = request.email().toLowerCase();

        if(userRepository.existsByEmail(email)){
            throw new RuntimeException("Email already exists");
        }

        String hashedPassword = passwordEncoder.encode(request.password());

        AppUser user = new AppUser(email, hashedPassword, request.firstName().trim());

        AppUser savedUser = userRepository.save(user);

        return new RegisterResponse(
                savedUser.getId(),
                savedUser.getEmail(),
                savedUser.getFirstName());

    }
}

package com.example.mediacms.users.api;

import com.example.mediacms.security.jwt.JwtService;
import com.example.mediacms.users.api.dto.LoginRequest;
import com.example.mediacms.users.api.dto.RegisterRequest;
import com.example.mediacms.users.api.dto.TokenResponse;
import com.example.mediacms.users.model.Role;
import com.example.mediacms.users.model.User;
import com.example.mediacms.users.repo.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public AuthController(UserRepository repo, PasswordEncoder encoder, JwtService jwtService) {
        this.repo = repo;
        this.encoder = encoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public void register(@RequestBody @Valid RegisterRequest r) {
        if (repo.existsByUsername(r.username())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        }

        User u = new User();
        u.setUsername(r.username());
        u.setPasswordHash(encoder.encode(r.password()));
        u.setRole(Role.ROLE_USER);
        repo.save(u);
    }

    @PostMapping("/login")
    public TokenResponse login(@RequestBody @Valid LoginRequest r) {
        User u = repo.findByUsername(r.username())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));

        if (!encoder.matches(r.password(), u.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        String token = jwtService.generate(u.getUsername(), u.getRole().name());
        return new TokenResponse(token);
    }
}

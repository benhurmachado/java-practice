package com.premier.premier_league.http.controller;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.stream.Collectors;

import com.premier.premier_league.http.dto.login.LoginRequest;
import com.premier.premier_league.http.dto.login.LoginResponse;
import com.premier.premier_league.http.dto.signup.SignupRequest;
import com.premier.premier_league.http.dto.signup.SignupResponse;
import com.premier.premier_league.domain.user.User;
import com.premier.premier_league.domain.user.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtEncoder jwtEncoder;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    @Value("${app.jwt.issuer}") private String issuer;

    public AuthController(AuthenticationManager authManager, JwtEncoder jwtEncoder, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.authManager = authManager;
        this.jwtEncoder = jwtEncoder;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/signup")
    @ResponseStatus(HttpStatus.CREATED)
    public SignupResponse signup(@RequestBody SignupRequest req) {

        boolean verifyEmail = req.email() != null && !req.email().isBlank();

        if (req.name() == null || req.name().isBlank()
                || req.password() == null || req.password().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "name e password são obrigatórios");
        }

        if (verifyEmail) {
            if (userRepository.existsByEmail(req.email().trim().toLowerCase())) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "email já cadastrado");
            }
        }

        User user = new User();
        user.setName(req.name().trim());

        if (verifyEmail) {
            user.setEmail(req.email().trim().toLowerCase());
        }

        user.setPassword(passwordEncoder.encode(req.password()));

        User saved = userRepository.save(user);

        return new SignupResponse(saved.getId(), saved.getName(), saved.getEmail());
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest req) {

        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        req.email().trim().toLowerCase(),
                        req.password()
                )
        );

        Instant now = Instant.now();

        String scope = auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(" "));

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(issuer)
                .issuedAt(now)
                .expiresAt(now.plus(60, ChronoUnit.MINUTES))
                .subject(auth.getName())
                .claim("scope", scope)
                .build();

        JwsHeader jwsHeader = JwsHeader.with(MacAlgorithm.HS256).build();
        String token = jwtEncoder.encode(JwtEncoderParameters.from(jwsHeader, claims)).getTokenValue();

        return new LoginResponse(token);
    }
}
package com.finance.financeapi.security;

import com.finance.financeapi.dto.request.LoginRequest;
import com.finance.financeapi.dto.response.TokenResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;

    public AuthService(AuthenticationManager authenticationManager, UserDetailsService userDetailsService, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
    }

    public TokenResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        LoginRequest.email,
                        LoginRequest.senha
                )
        );

        UserDetails userDetails = userDetailsService.loadUserByUsername(LoginRequest.email);
        String token = jwtService.gerarToken(userDetails);

        return new TokenResponse(token, "Bearer", 86400000L);
    }
}

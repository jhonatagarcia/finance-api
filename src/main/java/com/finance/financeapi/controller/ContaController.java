package com.finance.financeapi.controller;

import com.finance.financeapi.dto.response.ContaResponse;
import com.finance.financeapi.service.ContaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contas")
@RequiredArgsConstructor
public class ContaController {

    private final ContaService contaService;

    @GetMapping("/me")
    public ResponseEntity<ContaResponse> buscarMinhaConta(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(contaService.buscarPorEmail(userDetails.getUsername()));
    }
}

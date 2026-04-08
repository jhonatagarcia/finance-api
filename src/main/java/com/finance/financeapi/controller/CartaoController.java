package com.finance.financeapi.controller;

import com.finance.financeapi.dto.request.SolicitarCartaoRequest;
import com.finance.financeapi.dto.response.CartaoResponse;
import com.finance.financeapi.service.CartaoService;
import com.finance.financeapi.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/cartoes")
@RequiredArgsConstructor
public class CartaoController {

    private final CartaoService cartaoService;
    private final UsuarioService usuarioService;

    @PostMapping("/solicitar")
    public ResponseEntity<CartaoResponse> solicitar(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestBody @Valid SolicitarCartaoRequest request
    ) {
        UUID usuarioId = usuarioService.buscarIdPorEmail(userDetails.getUsername());
        return ResponseEntity.status(HttpStatus.CREATED).body(cartaoService.solicitar(usuarioId, request));
    }

    @GetMapping
    public ResponseEntity<List<CartaoResponse>> listar(@AuthenticationPrincipal UserDetails userDetails) {
        UUID usuarioId = usuarioService.buscarIdPorEmail(userDetails.getUsername());
        return ResponseEntity.ok(cartaoService.listarPorUsuario(usuarioId));
    }
}

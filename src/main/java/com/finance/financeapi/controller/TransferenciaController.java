package com.finance.financeapi.controller;

import com.finance.financeapi.dto.request.TransferenciaRequest;
import com.finance.financeapi.dto.response.TransferenciaResponse;
import com.finance.financeapi.service.TransferenciaService;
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
@RequestMapping("/api/transferencias")
@RequiredArgsConstructor
public class TransferenciaController {

    private final TransferenciaService transferenciaService;
    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<TransferenciaResponse> transferir(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestBody @Valid TransferenciaRequest request
    ) {
        UUID usuarioId = usuarioService.buscarIdPorEmail(userDetails.getUsername());
        return ResponseEntity.status(HttpStatus.CREATED).body(transferenciaService.transferir(usuarioId, request));
    }

    @GetMapping
    public ResponseEntity<List<TransferenciaResponse>> listar(@AuthenticationPrincipal UserDetails userDetails) {
        UUID usuarioId = usuarioService.buscarIdPorEmail(userDetails.getUsername());
        return ResponseEntity.ok(transferenciaService.listarPorUsuario(usuarioId));
    }
}

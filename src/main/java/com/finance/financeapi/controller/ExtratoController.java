package com.finance.financeapi.controller;

import com.finance.financeapi.dto.response.ExtratoResponse;
import com.finance.financeapi.service.ExtratoService;
import com.finance.financeapi.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/extrato")
@RequiredArgsConstructor
public class ExtratoController {

    private final ExtratoService extratoService;
    private final UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<ExtratoResponse>> listar(@AuthenticationPrincipal UserDetails userDetails) {
        UUID usuarioId = usuarioService.buscarIdPorEmail(userDetails.getUsername());
        return ResponseEntity.ok(extratoService.listarPorUsuario(usuarioId));
    }
}

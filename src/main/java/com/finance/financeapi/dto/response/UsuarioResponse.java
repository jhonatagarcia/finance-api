package com.finance.financeapi.dto.response;

import com.finance.financeapi.domain.entity.Usuario;

import java.time.LocalDateTime;
import java.util.UUID;

public record UsuarioResponse(UUID id,
                              String nome,
                              String cpf,
                              String email,
                              LocalDateTime criadoEm) {

    public static UsuarioResponse from(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNome(),
                usuario.getCpf(),
                usuario.getEmail(),
                usuario.getCriadoEm()
        );
    }
    
}

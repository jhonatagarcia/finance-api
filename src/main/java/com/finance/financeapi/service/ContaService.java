package com.finance.financeapi.service;

import com.finance.financeapi.domain.entity.Conta;
import com.finance.financeapi.dto.response.ContaResponse;
import com.finance.financeapi.repository.ContaRepository;
import com.finance.financeapi.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ContaService {

    private final ContaRepository contaRepository;
    private final UsuarioRepository usuarioRepository;

    public ContaResponse buscarPorEmail(String email) {
        var usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Conta conta = contaRepository.findByUsuarioId(usuario.getId())
                .orElseThrow(() -> new RuntimeException("Conta não encontrada"));

        return ContaResponse.from(conta);
    }
}

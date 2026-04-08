package com.finance.financeapi.service;

import com.finance.financeapi.domain.entity.Conta;
import com.finance.financeapi.dto.response.ExtratoResponse;
import com.finance.financeapi.repository.ContaRepository;
import com.finance.financeapi.repository.ExtratoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ExtratoService {

    private final ExtratoRepository extratoRepository;
    private final ContaRepository contaRepository;

    public List<ExtratoResponse> listarPorUsuario(UUID usuarioId) {
        Conta conta = contaRepository.findByUsuarioId(usuarioId)
                .orElseThrow(() -> new RuntimeException("Conta não encontrada"));

        return extratoRepository.findByContaIdOrderByCriadoEmDesc(conta.getId())
                .stream()
                .map(ExtratoResponse::from)
                .toList();
    }
}

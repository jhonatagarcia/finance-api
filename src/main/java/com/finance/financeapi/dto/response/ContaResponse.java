package com.finance.financeapi.dto.response;

import com.finance.financeapi.domain.entity.Conta;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record ContaResponse(
        UUID id,
        String numeroConta,
        String agencia,
        BigDecimal saldo,
        Boolean ativa,
        LocalDateTime criadoEm
) {
    public static ContaResponse from(Conta conta) {
        return new ContaResponse(
                conta.getId(),
                conta.getNumeroConta(),
                conta.getAgencia(),
                conta.getSaldo(),
                conta.getAtiva(),
                conta.getCriadoEm()
        );
    }
}

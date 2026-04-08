package com.finance.financeapi.dto.response;

import com.finance.financeapi.domain.entity.Transferencia;
import com.finance.financeapi.domain.enums.Enums;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record TransferenciaResponse(
        UUID id,
        String contaOrigem,
        String contaDestino,
        BigDecimal valor,
        String descricao,
        Enums.StatusTransferencia status,
        LocalDateTime criadoEm) {

    public static TransferenciaResponse from(Transferencia transferencia) {
        return new TransferenciaResponse(
                transferencia.getId(),
                transferencia.getContaOrigem().getNumeroConta(),
                transferencia.getContaDestino().getNumeroConta(),
                transferencia.getValor(),
                transferencia.getDescricao(),
                transferencia.getStatus(),
                transferencia.getCriadoEm()
        );
    }
}

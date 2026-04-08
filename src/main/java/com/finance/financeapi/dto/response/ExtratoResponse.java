package com.finance.financeapi.dto.response;

import com.finance.financeapi.domain.entity.Extrato;
import com.finance.financeapi.domain.enums.Enums;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record ExtratoResponse(
        UUID id,
        Enums.TipoExtrato tipo,
        BigDecimal valor,
        BigDecimal saldoApos,
        String contaOrigem,
        String contaDestino,
        String descricao,
        LocalDateTime criadoEm) {

    public static ExtratoResponse from(Extrato extrato) {
        return new ExtratoResponse(
                extrato.getId(),
                extrato.getTipo(),
                extrato.getValor(),
                extrato.getSaldoApos(),
                extrato.getTransferencia().getContaOrigem().getNumeroConta(),
                extrato.getTransferencia().getContaDestino().getNumeroConta(),
                extrato.getTransferencia().getDescricao(),
                extrato.getCriadoEm()
        );
    }
}

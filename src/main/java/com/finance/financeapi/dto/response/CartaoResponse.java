package com.finance.financeapi.dto.response;

import com.finance.financeapi.domain.entity.Cartao;
import com.finance.financeapi.domain.enums.Enums;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record CartaoResponse(
        UUID id,
        String numeroCartao,
        LocalDate validade,
        BigDecimal limite,
        Enums.StatusCartao status) {

    public static CartaoResponse from(Cartao cartao) {
        return new CartaoResponse(
                cartao.getId(),
                cartao.getNumeroCartao(),
                cartao.getValidade(),
                cartao.getLimite(),
                cartao.getStatus()
        );
    }
}

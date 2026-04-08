package com.finance.financeapi.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record SolicitarCartaoRequest(
        @NotNull(message = "Limite é obrigatório")
        @Positive(message = "Limite deve ser maior que zero")
        BigDecimal limite) {
}

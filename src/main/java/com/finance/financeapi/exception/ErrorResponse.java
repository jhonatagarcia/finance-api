package com.finance.financeapi.exception;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        int status,
        String erro,
        String mensagem,
        LocalDateTime timestamp,
        List<CampoErro> campos
) {
    public record CampoErro(
            String campo,
            String mensagem
    ) {}

    public static ErrorResponse of(int status, String erro, String mensagem) {
        return new ErrorResponse(status, erro, mensagem, LocalDateTime.now(), null);
    }

    public static ErrorResponse of(int status, String erro, String mensagem, List<CampoErro> campos) {
        return new ErrorResponse(status, erro, mensagem, LocalDateTime.now(), campos);
    }
}

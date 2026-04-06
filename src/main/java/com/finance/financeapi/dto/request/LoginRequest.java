package com.finance.financeapi.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest() {

    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Email invalido")
    static String email;
    @NotBlank(message = "Senha é obrigatória")
    static String senha;
}

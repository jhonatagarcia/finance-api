package com.finance.financeapi.dto.response;

public record TokenResponse(String token,
                            String tipo,
                            Long expiracaoEm) {

}

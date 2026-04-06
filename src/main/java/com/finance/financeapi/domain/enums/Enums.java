package com.finance.financeapi.domain.enums;

public class Enums {

    public enum Role { USER, ADMIN }

    public enum StatusCartao { PENDENTE, ATIVO, BLOQUEADO, CANCELADO }

    public enum StatusTransferencia { PENDENTE, CONCLUIDA, FALHOU }

    public enum TipoExtrato { CREDITO, DEBITO }
}

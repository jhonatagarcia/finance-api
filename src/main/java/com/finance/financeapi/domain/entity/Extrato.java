package com.finance.financeapi.domain.entity;


import com.finance.financeapi.domain.enums.Enums;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "extrato")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Extrato {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "conta_id", nullable = false)
    private Conta conta;

    @ManyToOne
    @JoinColumn(name = "transferencia_id", nullable = false)
    private Transferencia transferencia;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Enums.TipoExtrato tipo;

    @Column(nullable = false)
    private BigDecimal valor;

    @Column(name = "saldo_apos", nullable = false)
    private BigDecimal saldoApos;

    @Column(name = "criado_em", nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    @PrePersist
    public void prePersist() {
        this.criadoEm = LocalDateTime.now();
    }
}

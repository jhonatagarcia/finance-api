package com.finance.financeapi.repository;

import com.finance.financeapi.domain.entity.Transferencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TransferenciaRepository extends JpaRepository<Transferencia, UUID> {

    List<Transferencia> findByContaOrigemId(UUID contaOrigemId);
    List<Transferencia> findByContaDestinoId(UUID contaDestinoId);
}
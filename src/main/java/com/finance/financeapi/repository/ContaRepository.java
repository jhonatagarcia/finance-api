package com.finance.financeapi.repository;

import com.finance.financeapi.domain.entity.Conta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ContaRepository extends JpaRepository<Conta, UUID> {

    Optional<Conta> findByNumeroConta(String numeroConta);
    Optional<Conta> findByUsuarioId(UUID usuarioId);
    boolean existsByNumeroConta(String numeroConta);
}

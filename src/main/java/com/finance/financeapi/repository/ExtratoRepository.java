package com.finance.financeapi.repository;

import com.finance.financeapi.domain.entity.Extrato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ExtratoRepository extends JpaRepository<Extrato, UUID> {

    List<Extrato> findByContaIdOrderByCriadoEmDesc(UUID contaId);
}

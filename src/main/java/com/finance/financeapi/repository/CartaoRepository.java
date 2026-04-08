package com.finance.financeapi.repository;

import com.finance.financeapi.domain.entity.Cartao;
import com.finance.financeapi.domain.entity.Transferencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CartaoRepository extends JpaRepository<Cartao, UUID> {

    List<Cartao> findByContaId(UUID contaId);
}

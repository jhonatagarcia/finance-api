package com.finance.financeapi.service;
import com.finance.financeapi.domain.entity.Cartao;
import com.finance.financeapi.domain.entity.Conta;
import com.finance.financeapi.dto.request.SolicitarCartaoRequest;
import com.finance.financeapi.dto.response.CartaoResponse;
import com.finance.financeapi.repository.CartaoRepository;
import com.finance.financeapi.repository.ContaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CartaoService {

    private final CartaoRepository cartaoRepository;
    private final ContaRepository contaRepository;

    @Transactional
    public CartaoResponse solicitar(UUID usuarioId, SolicitarCartaoRequest request) {
        Conta conta = contaRepository.findByUsuarioId(usuarioId)
                .orElseThrow(() -> new RuntimeException("Conta não encontrada"));

        Cartao cartao = Cartao.builder()
                .conta(conta)
                .numeroCartao(gerarNumeroCartao())
                .validade(LocalDate.now().plusYears(4))
                .cvv(gerarCvv())
                .limite(request.limite())
                .build();

        return CartaoResponse.from(cartaoRepository.save(cartao));
    }

    public List<CartaoResponse> listarPorUsuario(UUID usuarioId) {
        Conta conta = contaRepository.findByUsuarioId(usuarioId)
                .orElseThrow(() -> new RuntimeException("Conta não encontrada"));

        return cartaoRepository.findByContaId(conta.getId())
                .stream()
                .map(CartaoResponse::from)
                .toList();
    }

    private String gerarNumeroCartao() {
        return String.valueOf((long) (Math.random() * 9_000_000_000_000_000L) + 1_000_000_000_000_000L);
    }

    private String gerarCvv() {
        return String.valueOf((int) (Math.random() * 900) + 100);
    }

}

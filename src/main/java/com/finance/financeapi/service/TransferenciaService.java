package com.finance.financeapi.service;

import com.finance.financeapi.domain.entity.Conta;
import com.finance.financeapi.domain.entity.Extrato;
import com.finance.financeapi.domain.entity.Transferencia;
import com.finance.financeapi.domain.enums.Enums;
import com.finance.financeapi.dto.request.TransferenciaRequest;
import com.finance.financeapi.dto.response.TransferenciaResponse;
import com.finance.financeapi.repository.ContaRepository;
import com.finance.financeapi.repository.ExtratoRepository;
import com.finance.financeapi.repository.TransferenciaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransferenciaService {

    private final TransferenciaRepository transferenciaRepository;
    private final ContaRepository contaRepository;
    private final ExtratoRepository extratoRepository;

    @Transactional
    public TransferenciaResponse transferir(UUID usuarioId, TransferenciaRequest request) {
        Conta contaOrigem = contaRepository.findByUsuarioId(usuarioId)
                .orElseThrow(() -> new RuntimeException("Conta de origem não encontrada"));

        Conta contaDestino = contaRepository.findByNumeroConta(request.numeroContaDestino())
                .orElseThrow(() -> new RuntimeException("Conta de destino não encontrada"));

        if (contaOrigem.getId().equals(contaDestino.getId())) {
            throw new RuntimeException("Não é possível transferir para a própria conta");
        }

        if (contaOrigem.getSaldo().compareTo(request.valor()) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }

        contaOrigem.setSaldo(contaOrigem.getSaldo().subtract(request.valor()));
        contaDestino.setSaldo(contaDestino.getSaldo().add(request.valor()));

        contaRepository.save(contaOrigem);
        contaRepository.save(contaDestino);

        Transferencia transferencia = Transferencia.builder()
                .contaOrigem(contaOrigem)
                .contaDestino(contaDestino)
                .valor(request.valor())
                .descricao(request.descricao())
                .status(Enums.StatusTransferencia.CONCLUIDA)
                .build();

        transferenciaRepository.save(transferencia);

        extratoRepository.save(Extrato.builder()
                .conta(contaOrigem)
                .transferencia(transferencia)
                .tipo(Enums.TipoExtrato.DEBITO)
                .valor(request.valor())
                .saldoApos(contaOrigem.getSaldo())
                .build());

        extratoRepository.save(Extrato.builder()
                .conta(contaDestino)
                .transferencia(transferencia)
                .tipo(Enums.TipoExtrato.CREDITO)
                .valor(request.valor())
                .saldoApos(contaDestino.getSaldo())
                .build());

        return TransferenciaResponse.from(transferencia);
    }

    public List<TransferenciaResponse> listarPorUsuario(UUID usuarioId) {
        Conta conta = contaRepository.findByUsuarioId(usuarioId)
                .orElseThrow(() -> new RuntimeException("Conta não encontrada"));

        return transferenciaRepository.findByContaOrigemId(conta.getId())
                .stream()
                .map(TransferenciaResponse::from)
                .toList();
    }
}

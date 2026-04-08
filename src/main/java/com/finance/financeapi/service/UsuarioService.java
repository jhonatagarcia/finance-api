package com.finance.financeapi.service;

import com.finance.financeapi.domain.entity.Conta;
import com.finance.financeapi.domain.entity.Usuario;
import com.finance.financeapi.domain.enums.Enums;
import com.finance.financeapi.dto.request.CriarUsuarioRequest;
import com.finance.financeapi.dto.response.UsuarioResponse;
import com.finance.financeapi.repository.ContaRepository;
import com.finance.financeapi.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final ContaRepository contaRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UsuarioResponse criar(CriarUsuarioRequest request) {

        if (usuarioRepository.existsByEmail(request.email())) {
            throw new RuntimeException("Email já cadastrado");
        }
        if (usuarioRepository.existsByCpf(request.cpf())) {
            throw new RuntimeException("CPF já cadastrado");
        }

        Usuario usuario = Usuario.builder()
                .nome(request.nome())
                .cpf(request.cpf())
                .email(request.email())
                .senha(passwordEncoder.encode(request.senha()))
                .role(Enums.Role.USER)
                .build();

        usuarioRepository.save(usuario);

        Conta conta = Conta.builder()
                .usuario(usuario)
                .numeroConta(gerarNumeroConta())
                .agencia("0001")
                .build();

        contaRepository.save(conta);

        return UsuarioResponse.from(usuario);
    }

    public UsuarioResponse buscarPorId(UUID id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        return UsuarioResponse.from(usuario);
    }

    public UsuarioResponse buscarPorEmail(String email) {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        return UsuarioResponse.from(usuario);
    }

    public UUID buscarIdPorEmail(String email) {
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"))
                .getId();
    }

    private String gerarNumeroConta() {
        String numero;
        do {
            numero = String.valueOf((long) (Math.random() * 9_000_000_000L) + 1_000_000_000L);
        } while (contaRepository.existsByNumeroConta(numero));
        return numero;
    }
}

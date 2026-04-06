-- USUARIO
CREATE TABLE usuario (
                         id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                         nome VARCHAR(100) NOT NULL,
                         cpf VARCHAR(11) NOT NULL UNIQUE,
                         email VARCHAR(100) NOT NULL UNIQUE,
                         senha VARCHAR(255) NOT NULL,
                         role VARCHAR(20) NOT NULL DEFAULT 'USER',
                         criado_em TIMESTAMP NOT NULL DEFAULT now()
);

-- CONTA
CREATE TABLE conta (
                       id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                       usuario_id UUID NOT NULL UNIQUE,
                       numero_conta VARCHAR(20) NOT NULL UNIQUE,
                       agencia VARCHAR(10) NOT NULL,
                       saldo NUMERIC(15,2) NOT NULL DEFAULT 0.00,
                       ativa BOOLEAN NOT NULL DEFAULT true,
                       criado_em TIMESTAMP NOT NULL DEFAULT now(),
                       CONSTRAINT fk_conta_usuario FOREIGN KEY (usuario_id) REFERENCES usuario(id)
);

-- CARTAO
CREATE TABLE cartao (
                        id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                        conta_id UUID NOT NULL,
                        numero_cartao VARCHAR(16) NOT NULL UNIQUE,
                        validade DATE NOT NULL,
                        cvv VARCHAR(3) NOT NULL,
                        limite NUMERIC(15,2) NOT NULL DEFAULT 0.00,
                        status VARCHAR(20) NOT NULL DEFAULT 'PENDENTE',
                        criado_em TIMESTAMP NOT NULL DEFAULT now(),
                        CONSTRAINT fk_cartao_conta FOREIGN KEY (conta_id) REFERENCES conta(id)
);

-- TRANSFERENCIA
CREATE TABLE transferencia (
                               id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                               conta_origem_id UUID NOT NULL,
                               conta_destino_id UUID NOT NULL,
                               valor NUMERIC(15,2) NOT NULL,
                               descricao VARCHAR(255),
                               status VARCHAR(20) NOT NULL DEFAULT 'PENDENTE',
                               criado_em TIMESTAMP NOT NULL DEFAULT now(),
                               CONSTRAINT fk_transferencia_origem FOREIGN KEY (conta_origem_id) REFERENCES conta(id),
                               CONSTRAINT fk_transferencia_destino FOREIGN KEY (conta_destino_id) REFERENCES conta(id)
);

-- EXTRATO
CREATE TABLE extrato (
                         id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                         conta_id UUID NOT NULL,
                         transferencia_id UUID NOT NULL,
                         tipo VARCHAR(10) NOT NULL, -- 'CREDITO' ou 'DEBITO'
                         valor NUMERIC(15,2) NOT NULL,
                         saldo_apos NUMERIC(15,2) NOT NULL,
                         criado_em TIMESTAMP NOT NULL DEFAULT now(),
                         CONSTRAINT fk_extrato_conta FOREIGN KEY (conta_id) REFERENCES conta(id),
                         CONSTRAINT fk_extrato_transferencia FOREIGN KEY (transferencia_id) REFERENCES transferencia(id)
);
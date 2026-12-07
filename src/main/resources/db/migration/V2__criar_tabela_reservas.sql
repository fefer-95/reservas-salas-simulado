
-- Cria a tabela; o nome deve coincidir com @Table da entidade.
CREATE TABLE reservas (
    -- Chave primária numérica gerada pelo PostgreSQL.
    id                       BIGSERIAL    PRIMARY KEY,
    -- Coluna obrigatória; alinhe tipo e nome com a entidade Java.
    responsavel              VARCHAR(150) NOT NULL,
    -- Coluna obrigatória; alinhe tipo e nome com a entidade Java.
    email_responsavel        VARCHAR(150) NOT NULL,
    -- Coluna obrigatória; alinhe tipo e nome com a entidade Java.
    quantidade_participantes INTEGER      NOT NULL,
    -- Coluna obrigatória; alinhe tipo e nome com a entidade Java.
    data_hora_inicio         TIMESTAMP    NOT NULL,
    -- Coluna obrigatória; alinhe tipo e nome com a entidade Java.
    data_hora_fim            TIMESTAMP    NOT NULL,
    -- Coluna obrigatória; alinhe tipo e nome com a entidade Java.
    finalidade               VARCHAR(255) NOT NULL,
    -- Coluna obrigatória; alinhe tipo e nome com a entidade Java.
    status                   VARCHAR(20)  NOT NULL,
    -- Coluna obrigatória; alinhe tipo e nome com a entidade Java.
    sala_id                  BIGINT       NOT NULL,
    -- FK: garante que a sala referenciada exista. Crie a tabela pai primeiro.
    CONSTRAINT fk_reservas_sala FOREIGN KEY (sala_id) REFERENCES salas (id),
    -- Restrição de integridade: rejeita valores que não cumprem esta condição.
    CONSTRAINT ck_reservas_participantes CHECK (quantidade_participantes > 0),
    -- Restrição de integridade: rejeita valores que não cumprem esta condição.
    CONSTRAINT ck_reservas_periodo CHECK (data_hora_inicio < data_hora_fim),
    -- Restrição de integridade: rejeita valores que não cumprem esta condição.
    CONSTRAINT ck_reservas_status CHECK (status IN ('AGENDADA', 'CANCELADA', 'CONCLUIDA'))
);

-- Índice: acelera consultas por estes campos.
CREATE INDEX idx_reservas_sala_periodo ON reservas (sala_id, data_hora_inicio, data_hora_fim);
-- Índice: acelera consultas por estes campos.
CREATE INDEX idx_reservas_status ON reservas (status);

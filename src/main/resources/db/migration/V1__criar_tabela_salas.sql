
-- Cria a tabela; o nome deve coincidir com @Table da entidade.
CREATE TABLE salas (
    -- Chave primária numérica gerada pelo PostgreSQL.
    id          BIGSERIAL    PRIMARY KEY,
    -- Coluna obrigatória; alinhe tipo e nome com a entidade Java.
    nome        VARCHAR(120) NOT NULL,
    -- Coluna obrigatória; alinhe tipo e nome com a entidade Java.
    localizacao VARCHAR(200) NOT NULL,
    -- Coluna obrigatória; alinhe tipo e nome com a entidade Java.
    capacidade  INTEGER      NOT NULL,
    -- Coluna obrigatória; alinhe tipo e nome com a entidade Java.
    ativa       BOOLEAN      NOT NULL DEFAULT TRUE,
    -- Restrição de integridade: rejeita valores que não cumprem esta condição.
    CONSTRAINT ck_salas_capacidade CHECK (capacidade > 0)
);

-- =========================
-- TABELA CONSOLIDADA
-- =========================

CREATE TABLE endereco (
    cep CHAR(8) NOT NULL,

    logradouro VARCHAR(255),
    bairro VARCHAR(255),
    localidade VARCHAR(255),
    uf CHAR(2),

    tipo_endereco ENUM (
        'RESIDENCIAL',
        'EMPRESARIAL',
        'OPERACIONAL'
    ) NOT NULL,

    origem ENUM (
        'BASICO',
        'MASTER'
    ) NOT NULL,

    codigo_origem INT,

    PRIMARY KEY (cep)
);

CREATE INDEX idx_endereco_origem ON endereco (origem);

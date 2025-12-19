-- =========================
-- TABELAS MASTER (E-DNE)
-- =========================

CREATE TABLE master_grande_usuario (
    gru_nu INT NOT NULL,
    ufe_sg CHAR(2),
    loc_nu INT,
    log_no VARCHAR(255),
    bai_no VARCHAR(255),
    cep CHAR(8),
    PRIMARY KEY (gru_nu)
);

CREATE TABLE master_unidade_operacional (
    uop_nu INT NOT NULL,
    ufe_sg CHAR(2),
    loc_nu INT,
    uop_no VARCHAR(255),
    log_no VARCHAR(255),
    bai_no VARCHAR(255),
    cep CHAR(8),
    PRIMARY KEY (uop_nu)
);

CREATE TABLE master_cep_especial (
    cep CHAR(8) NOT NULL,
    descricao VARCHAR(255),
    PRIMARY KEY (cep)
);

-- Índices
CREATE INDEX idx_master_gru_cep ON master_grande_usuario (cep);
CREATE INDEX idx_master_uop_cep ON master_unidade_operacional (cep);

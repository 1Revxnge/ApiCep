-- =========================
-- TABELAS BASICO (E-DNE)
-- =========================

CREATE TABLE basico_logradouro (
    log_nu INT NOT NULL,
    ufe_sg CHAR(2) NOT NULL,
    loc_nu INT NOT NULL,
    log_no VARCHAR(255),
    log_tipo VARCHAR(50),
    PRIMARY KEY (log_nu)
);

CREATE TABLE basico_bairro (
    bai_nu INT NOT NULL,
    ufe_sg CHAR(2),
    loc_nu INT,
    bai_no VARCHAR(255),
    PRIMARY KEY (bai_nu)
);

CREATE TABLE basico_localidade (
    loc_nu INT NOT NULL,
    ufe_sg CHAR(2),
    loc_no VARCHAR(255),
    cep CHAR(8),
    PRIMARY KEY (loc_nu)
);

CREATE TABLE basico_cep (
    cep CHAR(8) NOT NULL,
    log_nu INT,
    bai_nu INT,
    loc_nu INT,
    ufe_sg CHAR(2),
    PRIMARY KEY (cep)
);

-- Índices importantes
CREATE INDEX idx_basico_cep_log ON basico_cep (log_nu);
CREATE INDEX idx_basico_cep_bai ON basico_cep (bai_nu);

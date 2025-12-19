package com.seuusuario.cepapi.model.basico;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "basico_logradouro")
public class BasicoLogradouro {

    @Id
    @Column(name = "log_nu")
    private Integer logNu;

    // 🔧 AJUSTE IMPORTANTE (CHAR no banco)
    @Column(name = "uf", columnDefinition = "CHAR(2)")
    private String uf;

    @Column(name = "loc_nu")
    private Integer locNu;

    @Column(name = "nome")
    private String nome;

    @Column(name = "tipo")
    private String tipo;

    // ===== CAMPOS TRANSIENTES (USADOS SOMENTE NO BATCH) =====

    @Transient
    private String baiNu;

    @Transient
    private String complemento;

    @Transient
    private String faixa;

    @Transient
    private String cep;

    @Transient
    private String situacao;

    @Transient
    private String nomeAbreviado;

    // ===== GETTERS E SETTERS =====

    public Integer getLogNu() {
        return logNu;
    }

    public void setLogNu(Integer logNu) {
        this.logNu = logNu;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    public Integer getLocNu() {
        return locNu;
    }

    public void setLocNu(Integer locNu) {
        this.locNu = locNu;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getBaiNu() {
        return baiNu;
    }

    public void setBaiNu(String baiNu) {
        this.baiNu = baiNu;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getFaixa() {
        return faixa;
    }

    public void setFaixa(String faixa) {
        this.faixa = faixa;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    public String getNomeAbreviado() {
        return nomeAbreviado;
    }

    public void setNomeAbreviado(String nomeAbreviado) {
        this.nomeAbreviado = nomeAbreviado;
    }
}

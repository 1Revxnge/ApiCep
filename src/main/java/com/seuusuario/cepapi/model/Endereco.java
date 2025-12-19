package com.seuusuario.cepapi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "endereco")
public class Endereco {

    @Id
    @Column(length = 8)
    private String cep;

    private String logradouro;
    private String bairro;
    private String localidade;
    private String uf;

    @Enumerated(EnumType.STRING)
    private OrigemEndereco origem;

    // getters e setters

    public enum OrigemEndereco {
        BASICO,
        MASTER
    }

}

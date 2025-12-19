package com.seuusuario.cepapi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.seuusuario.cepapi.model.basico.BasicoLogradouro;
import com.seuusuario.cepapi.service.LogradouroService;

@RestController
public class LogradouroController {

    private final LogradouroService service;

    public LogradouroController(LogradouroService service) {
        this.service = service;
    }

    // 🔎 Busca simples por nome
    @GetMapping("/logradouro")
    public List<BasicoLogradouro> buscarPorNome(
            @RequestParam String nome) {

        return service.buscarPorNome(nome);
    }
    

    // 🔎 Busca por UF + nome
    @GetMapping("/logradouro/uf")
    public List<BasicoLogradouro> buscarPorUf(
            @RequestParam String uf,
            @RequestParam String nome) {

        return service.buscarPorUfENome(uf, nome);
    }
    
}

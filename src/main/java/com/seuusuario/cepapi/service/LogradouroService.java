package com.seuusuario.cepapi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.seuusuario.cepapi.model.basico.BasicoLogradouro;
import com.seuusuario.cepapi.repository.BasicoLogradouroRepository;

@Service
public class LogradouroService {

    private final BasicoLogradouroRepository repository;

    public LogradouroService(BasicoLogradouroRepository repository) {
        this.repository = repository;
    }

    public List<BasicoLogradouro> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    public List<BasicoLogradouro> buscarPorUfENome(String uf, String nome) {
        return repository.findByUfAndNomeContainingIgnoreCase(uf, nome);
    }
}

package com.seuusuario.cepapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.seuusuario.cepapi.model.basico.BasicoLogradouro;

@Repository
public interface BasicoLogradouroRepository
        extends JpaRepository<BasicoLogradouro, Integer> {

    List<BasicoLogradouro> findByNomeContainingIgnoreCase(String nome);

    List<BasicoLogradouro> findByUfAndNomeContainingIgnoreCase(
            String uf,
            String nome
    );
    
}


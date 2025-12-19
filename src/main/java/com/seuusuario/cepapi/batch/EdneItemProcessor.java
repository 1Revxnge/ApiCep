package com.seuusuario.cepapi.batch;

import com.seuusuario.cepapi.model.basico.BasicoLogradouro;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class EdneItemProcessor
        implements ItemProcessor<BasicoLogradouro, BasicoLogradouro> {

    @Override
    public BasicoLogradouro process(BasicoLogradouro item) {

        if (item.getNome() == null || item.getNome().isBlank()) {
            return null; // ignora registro inválido
        }

        item.setNome(item.getNome().trim());

        return item;
    }
}

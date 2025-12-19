package com.seuusuario.cepapi.batch;

import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.seuusuario.cepapi.model.basico.BasicoLogradouro;
import com.seuusuario.cepapi.repository.BasicoLogradouroRepository;

@Component
public class EdneItemWriter implements ItemWriter<BasicoLogradouro> {

    private final BasicoLogradouroRepository repository;

    public EdneItemWriter(BasicoLogradouroRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public void write(Chunk<? extends BasicoLogradouro> items) {
        repository.saveAll(items);
    }
}

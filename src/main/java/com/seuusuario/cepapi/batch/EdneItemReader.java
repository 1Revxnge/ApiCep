package com.seuusuario.cepapi.batch;


import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import com.seuusuario.cepapi.model.basico.BasicoLogradouro;

@Configuration
public class EdneItemReader {

    public FlatFileItemReader<BasicoLogradouro> reader(String filename) {

        return new FlatFileItemReaderBuilder<BasicoLogradouro>()
                .name("basicoLogradouroReader-" + filename)
                .resource(new ClassPathResource(
                        "data/basico/DELIMITADO/" + filename
                ))
                .linesToSkip(1)
                .delimited()
                .delimiter("@")
                .names(
                        "logNu",
                        "uf",
                        "locNu",
                        "baiNu",
                        "complemento",
                        "nome",
                        "faixa",
                        "cep",
                        "tipo",
                        "situacao",
                        "nomeAbreviado"
                )
                .targetType(BasicoLogradouro.class)
                .build();
    }
}

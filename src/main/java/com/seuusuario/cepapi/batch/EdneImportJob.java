package com.seuusuario.cepapi.batch;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.batch.core.Step;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.transaction.PlatformTransactionManager;

import com.seuusuario.cepapi.model.basico.BasicoLogradouro;

@Configuration
public class EdneImportJob {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private PlatformTransactionManager transactionManager;

    @Autowired
    private EdneItemReader reader;

    @Autowired
    private EdneItemProcessor processor;

    @Autowired
    private EdneItemWriter writer;

    public Step stepForFile(String filename) {

        return new StepBuilder("step-" + filename, jobRepository)
                .<BasicoLogradouro, BasicoLogradouro>chunk(1000, transactionManager)
                .reader(reader.reader(filename))
                .processor(processor)
                .writer(writer)
                .build();
    }

    public List<String> listFiles() throws IOException {

        ResourcePatternResolver resolver =
                new PathMatchingResourcePatternResolver();

        Resource[] resources =
                resolver.getResources(
                    "classpath:data/basico/DELIMITADO/LOG_LOGRADOURO_*.TXT"
                );

        List<String> files = new ArrayList<>();

        for (Resource resource : resources) {
            files.add(resource.getFilename());
        }

        return files;
    }
}



package com.seuusuario.cepapi.batch;

import java.io.IOException;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.job.builder.SimpleJobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EdneJobConfig {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private EdneImportJob edneImportJob;

    @Bean
    public Job edneImportJobBean() throws Exception {

        JobBuilder jobBuilder =
                new JobBuilder("edneImportJob", jobRepository);

        SimpleJobBuilder job =
                jobBuilder.start(
                    edneImportJob.stepForFile("LOG_LOGRADOURO_AC.TXT")
                );

        for (String file : edneImportJob.listFiles()) {
            job = job.next(edneImportJob.stepForFile(file));
        }

        return job.build();
    }
}


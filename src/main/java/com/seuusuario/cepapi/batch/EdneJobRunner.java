package com.seuusuario.cepapi.batch;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class EdneJobRunner implements CommandLineRunner {

    private final JobLauncher jobLauncher;
    private final Job edneImportJob;

    public EdneJobRunner(JobLauncher jobLauncher, Job edneImportJob) {
        this.jobLauncher = jobLauncher;
        this.edneImportJob = edneImportJob;
    }

    @Override
    public void run(String... args) throws Exception {

        JobParameters params = new JobParametersBuilder()
                .addLong("run.id", System.currentTimeMillis())
                .toJobParameters();

        jobLauncher.run(edneImportJob, params);
    }
}


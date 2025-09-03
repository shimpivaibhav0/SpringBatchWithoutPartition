package com.spring.SpringBatch.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.JobParametersInvalidException;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/springBatch")
@Slf4j
public class CustomerController {

    @Autowired
    public JobLauncher jobLauncher;

    @Autowired
    public Job job;

    @PostMapping("/job")
    public void executeJob(){
        log.info("Inside controller .. Running job...");
        JobParameters parameters = new JobParametersBuilder()
                .addLong("StartJobAt", System.currentTimeMillis())
                .toJobParameters();

        try {
            jobLauncher.run(job,parameters);
            log.info("Batch Job Complete ");
        } catch (JobExecutionAlreadyRunningException | JobRestartException | JobInstanceAlreadyCompleteException |
                 JobParametersInvalidException e) {
            throw new RuntimeException(e);
        }
    }
}

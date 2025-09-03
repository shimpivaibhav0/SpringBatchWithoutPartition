package com.spring.SpringBatch.listener;

import com.spring.SpringBatch.Entity.Customer;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.jdbc.core.DataClassRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
//@Slf4j
public class JobCompletionNotificationListener implements JobExecutionListener {
    private final JdbcTemplate jdbcTemplate;

    public JobCompletionNotificationListener(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void afterJob(JobExecution jobExecution) {
        if(jobExecution.getStatus() == BatchStatus.COMPLETED){
           // log.info("The Job is executed Successfully");
            System.out.println("The Job is executed Successfully");
            jdbcTemplate.query("select * from customer where ",new DataClassRowMapper<>(Customer.class))
                    .forEach(cust -> System.out.println("found < {"+cust+"} > in DB "));

        }
    }
}

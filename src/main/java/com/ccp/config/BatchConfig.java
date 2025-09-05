package com.ccp.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import com.ccp.listner.JobCompletionNotificationListener;
import com.ccp.model.User;
import com.ccp.processor.UserItemProcessor;
import com.ccp.reader.UserItemReader;
import com.ccp.writer.UserItemWriter;

@Configuration
@EnableBatchProcessing
public class BatchConfig {
    @Autowired
    private UserItemReader userItemReader;
    @Autowired
    private UserItemProcessor userItemProcessor;
    @Autowired
    private UserItemWriter userItemWriter;
    @Autowired
    private JobCompletionNotificationListener listener;

    @Bean
    public Job importUserJob(JobRepository jobRepository, Step step1) {
        return new JobBuilder("importUserJob", jobRepository)
                .incrementer(new RunIdIncrementer())
                .listener(listener)
                .flow(step1)
                .end()
                .build();
    }

    @Bean
    public Step step1(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("step1", jobRepository)
                .<User, User>chunk(10)
                .reader(userItemReader)
                .processor(userItemProcessor)
                .writer(userItemWriter)
                .transactionManager(transactionManager)
                .build();
    }
}
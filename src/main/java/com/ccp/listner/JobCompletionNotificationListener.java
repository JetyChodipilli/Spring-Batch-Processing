package com.ccp.listner;

import com.ccp.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.listener.JobExecutionListenerSupport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JobCompletionNotificationListener extends JobExecutionListenerSupport {

    private static final Logger log = LoggerFactory.getLogger(JobCompletionNotificationListener.class);
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public JobCompletionNotificationListener(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void afterJob(JobExecution jobExecution) {
        if (jobExecution.getStatus() == BatchStatus.COMPLETED) {
            log.info("🎉 Batch Job Completed Successfully! Verifying results in the database...");

            try {
                List<User> users = jdbcTemplate.query(
                    "SELECT id, first_name, last_name, email FROM user",
                    (rs, rowNum) -> {
                        User user = new User();
                        user.setId(rs.getLong("id"));
                        user.setFirstName(rs.getString("first_name"));
                        user.setLastName(rs.getString("last_name"));
                        user.setEmail(rs.getString("email"));
                        return user;
                    }
                );

                if (users.isEmpty()) {
                    log.warn("⚠️ No users found in the database.");
                } else {
                    log.info("✅ Retrieved {} users from the database.", users.size());
                    for (User user : users) {
                        log.info("Found user: ID={}, Name={} {}, Email={}",
                                user.getId(), user.getFirstName(), user.getLastName(), user.getEmail());
                    }
                }
            } catch (Exception e) {
                log.error("❌ Error while verifying job results: {}", e.getMessage(), e);
            }
            
        }
    }
}
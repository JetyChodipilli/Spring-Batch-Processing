package com.ccp.writer;

import org.springframework.batch.item.database.JpaItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ccp.model.User;

import jakarta.persistence.EntityManagerFactory;
@Component
public class UserItemWriter extends JpaItemWriter<User> {
	
	 @Autowired
	  public UserItemWriter(EntityManagerFactory entityManagerFactory) {
	        setEntityManagerFactory(entityManagerFactory);
	    }

}

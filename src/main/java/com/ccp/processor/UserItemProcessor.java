package com.ccp.processor;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import com.ccp.model.User;
@Component
public class UserItemProcessor implements ItemProcessor<User,User>{
	

	@Override
	public User process(User user) {
		user.setEmail(user.getEmail().toUpperCase());
		return user;
	}
}

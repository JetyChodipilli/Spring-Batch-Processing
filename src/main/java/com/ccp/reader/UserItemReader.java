package com.ccp.reader;

import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.ccp.model.User;
@Component
public class UserItemReader extends FlatFileItemReader<User> {
	
	public UserItemReader() {
		setResource(new ClassPathResource("data.csv"));
		setLinesToSkip(1); //Skip header
		setLineMapper(new DefaultLineMapper<>() {{
			setLineTokenizer(new DelimitedLineTokenizer() {{
				setNames("id", "firstName", "lastName", "email");
			}});
			setFieldSetMapper(new BeanWrapperFieldSetMapper<>() {{
				setTargetType(User.class);
			}});
		}});
	
	}

}


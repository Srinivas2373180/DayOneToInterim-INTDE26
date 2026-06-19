package com.cts.springexample.annotationbasedscope;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class Config {

	@Bean
	@Scope("prototype")
	public SpringBean mybean()
	{
		return new SpringBean();
	}
	

	
}

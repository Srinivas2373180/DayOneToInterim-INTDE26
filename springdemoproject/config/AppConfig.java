package com.cts.springdemoproject.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cts.springdemoproject.model.ClassABC;
import com.cts.springdemoproject.model.ClassXYZ;

@Configuration
public class AppConfig {

	 @Bean("bean1")
	    public ClassABC classABC()
	    {
	        return new ClassABC();
	    }
	 
	    @Bean("bean2")
	    public ClassXYZ classXYZ()
	    {
	        return new ClassXYZ();
	    }
}

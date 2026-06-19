package com.cts.springdemoproject.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cts.springdemoproject.model.HelloWorld;

@Configuration
public class HelloWorldConfig {

	
	@Bean 
	   public HelloWorld helloWorld(){
	      return new HelloWorld();
	   }
}

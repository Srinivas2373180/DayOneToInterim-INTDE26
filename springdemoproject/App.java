package com.cts.springdemoproject;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.cts.springdemoproject.config.HelloWorldConfig;
import com.cts.springdemoproject.model.HelloWorld;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

ApplicationContext context=new AnnotationConfigApplicationContext(HelloWorldConfig.class);

HelloWorld helloWorld=context.getBean(HelloWorld.class);


	helloWorld.setMessage("Good Morning");
	helloWorld.getMessage();

    }
}

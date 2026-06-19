package com.cts.springexample;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cts.springexample.model.Student;

public class App 
{
    public static void main( String[] args )
    {

    	ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
    	Student student=(Student)context.getBean("studentBean");
    	
    	System.out.println(student);
    	
    	
    }
}

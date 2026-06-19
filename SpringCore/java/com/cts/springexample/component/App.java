package com.cts.springexample.component;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

	public static void main(String[] args) {

ApplicationContext context=new ClassPathXmlApplicationContext("com/cts/springexample/component/beans.xml");
	
	Student student=(Student)context.getBean("studentBean");
	
	System.out.println(student);
	}

}

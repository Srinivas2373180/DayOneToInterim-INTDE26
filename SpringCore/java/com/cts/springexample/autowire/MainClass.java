package com.cts.springexample.autowire;

import javax.swing.AbstractAction;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainClass {

	public static void main(String[] args) {

		AbstractApplicationContext context=new ClassPathXmlApplicationContext("autowire.xml");
	
		
		Emp e=context.getBean("emp1",Emp.class);
		
		System.out.println(e);
		
		context.registerShutdownHook(); //called destroy method
	}

}

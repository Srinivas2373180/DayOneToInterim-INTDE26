package com.cts.springexample;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cts.springexample.model.Employ;

public class EmployMain {

	public static void main(String[] args) {


		ApplicationContext context=new ClassPathXmlApplicationContext("employ.xml");
		
		Employ emp=(Employ) context.getBean("empBean");
		
		System.out.println(emp);

	}

}

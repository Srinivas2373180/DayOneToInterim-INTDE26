package com.cts.springexample.scopes;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {

	public static void main(String[] args) {

ApplicationContext context=new ClassPathXmlApplicationContext("com/cts/springexample/scopes/beans.xml");

	Student s1=(Student)context.getBean("student");
	Student s2=(Student)context.getBean("student");
	
	s1.display();

	System.out.println("Objects are equals :"+(s1==s2));
	System.out.println("hascode :"+s1.hashCode());
	System.out.println("hascode :"+s2.hashCode());
	
	//	ApplicationContext context=new AnnotationConfigApplicationContext("AppConfig.class");
		
//		Student s=context.getBean(Student.class);
		
	//	s.display();
	}

}

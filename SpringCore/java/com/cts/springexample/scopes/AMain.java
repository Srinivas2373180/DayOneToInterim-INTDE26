package com.cts.springexample.scopes;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context=new AnnotationConfigApplicationContext(AAppConfig.class);
	
		AnnotationbasedStudent student=context.getBean(AnnotationbasedStudent.class);
		
		student.display();
	}

}

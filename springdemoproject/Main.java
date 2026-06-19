package com.cts.springdemoproject;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.cts.springdemoproject.config.AppConfig;
import com.cts.springdemoproject.model.ClassABC;
import com.cts.springdemoproject.model.ClassXYZ;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		
		ClassABC classABC=(ClassABC) context.getBean("bean1");
		System.out.println(classABC.toString());
		
		ClassXYZ classXYZ=(ClassXYZ) context.getBean("bean2");
		System.out.println(classXYZ.toString());
		
		
		
		
	}

}

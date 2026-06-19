package com.cts.springexample.autowire;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
		
		HelloWorld singletonBean1=(HelloWorld)context.getBean("singletonBean");
		
		System.out.println(singletonBean1.getMessage());
		System.out.println("HashCode is  :"+singletonBean1.hashCode());
	
	
		HelloWorld singletonBean2=(HelloWorld)context.getBean("singletonBean");
		
		System.out.println(singletonBean2.getMessage());
		System.out.println("HashCode is  :"+singletonBean2.hashCode());
	
		
		
	HelloWorld prototypeBean1=(HelloWorld)context.getBean("prototypeBean");
		
		System.out.println(prototypeBean1.getMessage());
		System.out.println("HashCode is  :"+prototypeBean1.hashCode());
	
	
		HelloWorld prototypeBean2=(HelloWorld)context.getBean("prototypeBean");
		
		System.out.println(prototypeBean2.getMessage());
		System.out.println("HashCode is  :"+prototypeBean2.hashCode());
	
	}

}

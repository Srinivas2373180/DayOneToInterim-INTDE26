package com.cts.springexample.scopexmlbased;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {

	public static void main(String[] args) {

ApplicationContext context=new ClassPathXmlApplicationContext("com/cts/springexample/scopexmlbased/beans.xml");
	
	HelloWorld singletonObj1= (HelloWorld) context.getBean("singletonBean");
	HelloWorld singletonObj2= (HelloWorld) context.getBean("singletonBean");
	
	System.out.println(singletonObj1.hashCode());
	System.out.println(singletonObj2.hashCode());
	System.out.println(singletonObj1==singletonObj2);
	
	
	HelloWorld prototypeObj1= (HelloWorld) context.getBean("singletonBean");
	HelloWorld prototypeObj2= (HelloWorld) context.getBean("singletonBean");
	
	System.out.println(prototypeObj1.hashCode());
	System.out.println(prototypeObj2.hashCode());
	System.out.println(prototypeObj1==prototypeObj2);
	
	
	
	
	}

}

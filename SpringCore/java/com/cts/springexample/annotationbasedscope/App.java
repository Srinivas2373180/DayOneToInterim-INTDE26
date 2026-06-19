package com.cts.springexample.annotationbasedscope;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		AnnotationConfigApplicationContext cx=new AnnotationConfigApplicationContext();
		
		cx.register(Config.class);

		cx.refresh();
		
		SpringBean sb1=cx.getBean(SpringBean.class);
		SpringBean sb2=cx.getBean(SpringBean.class);
		
		System.out.println(sb1.hashCode());
		System.out.println(sb2.hashCode());
		
	}

}

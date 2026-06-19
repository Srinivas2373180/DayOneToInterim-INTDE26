package com.cts.springexample.scopes;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

//@Component
@Scope("prototype")
public class Student {

	private String name;
	
	void display()
	{
		System.out.println(name);
	}

	public void setName(String name) {
		this.name = name;
	}
	
}

package com.cts.java8features;

public class RunnableDemo {

	public static void main(String[] args) {

		Runnable r= () -> { System.out.println("Welcome to Multi Theading");};
		
		new Thread(r).start();
	//	Thread t=new Thread(r);
	//	t.start();
		
	}

}

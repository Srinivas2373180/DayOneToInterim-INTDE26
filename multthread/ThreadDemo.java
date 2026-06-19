package com.cts.multthread;

public class ThreadDemo {

	public static void main(String[] args) {


		Thread t=new Thread();
		//Thread t=Thread.currentThread();
		System.out.println(t);
		
		System.out.println("Thread name :"+t.getName());
		System.out.println("Thread Priority :"+t.getPriority());
		
		t.setName("Cognizant");
		t.setPriority(8);
		System.out.println(t);
		System.out.println("Thread name :"+t.getName());
		System.out.println("Thread Priority :"+t.getPriority());


		System.out.println("Thread Min Priority :"+t.MIN_PRIORITY);
		System.out.println("Thread Normal Priority :"+t.NORM_PRIORITY);
		System.out.println("Thread Max Priority :"+t.MAX_PRIORITY);
		

		System.out.println(t.isAlive());

		t.start();
		System.out.println(t.isAlive());

		System.out.println(t.isDaemon());
		
		//t.setDaemon(true);

		if(t.isDaemon())
		{
			System.out.println("Current Thread is Daemon Thread");
		}
		else
		{
			System.out.println("Current Thread is Use Thread");
		}
	

	}

}

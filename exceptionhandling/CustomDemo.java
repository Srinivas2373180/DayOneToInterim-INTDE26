package com.cts.exceptionhandling;

public class CustomDemo {


	public  static void sum(int a, int b) throws MyException 
	{
	if(a<0)
	{
		throw new MyException(a);
	}
	else
	{
		System.out.println("Sum is  :"+(a+b));
	}
	}
	
	public static void main(String[] args) 

	{

		try {
			CustomDemo.sum(10, 5);
		} catch (MyException e) {
			// TODO Auto-generated catch block
			System.err.println(e);
		}
	
	}

}

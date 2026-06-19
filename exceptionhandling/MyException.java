package com.cts.exceptionhandling;

public class MyException extends Exception
{

	int ex;
	
	MyException(int x)
	{
	
		ex=x;
	}
	
	public String toString()
	{
		return "My Exception ["+ ex+" ] is less than zero";
	}
}

package com.cts.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Sample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a,b,c;
		
		Scanner sc=new Scanner(System.in);
		
		try
		{
		System.out.println("Enter a, b values ");
		a=sc.nextInt();
		b=sc.nextInt();
		
		int x[]=new int[10];
		
		c=a/b;
		System.out.println("Division is  :"+c);
	
		//System.out.println("20th positiion element is "+x[20]);
		}
		catch(ArithmeticException ex1)
		{
			System.err.println("Error-1 :"+ex1);
		}
		catch(InputMismatchException ex2)
		{
			System.err.println("Error -2 : "+ex2);
		}
		catch(ArrayIndexOutOfBoundsException ex3)
		{
			System.out.println("Error -3 "+ex3);
		}

		catch(Exception e)
		{
			System.out.println("Error :"+e);
		}
		finally
		{
			System.out.println("Program execution completed!");
		}
	}

}

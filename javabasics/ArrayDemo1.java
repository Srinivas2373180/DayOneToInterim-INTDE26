package com.cts.javabasics;

import java.util.Date;
import java.util.Scanner;

public class ArrayDemo1 {

	public static void main(String[] args) {


		int a[];
		
		a=new int[10];
		
		Scanner sc=new Scanner(System.in);
		
		Date dt=new Date();
		
		
		System.out.println("Enter 10 array elements ");
		
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Entered array elemenrs are ");
		for(int i=0;i<a.length;i++)
			System.out.println(a[i]);
	
	
	
		//foreach
		System.out.println("Using enhanced For loop");
		for(int x : a)
		{
			System.out.println(x);
		}
	}

}

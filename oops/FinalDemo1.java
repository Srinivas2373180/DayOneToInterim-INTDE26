package com.cts.oops;

 class Base
{

	 int i;
}

class Derive extends Base
{

	int i;
	
	 void show(int x, int y)
		{

		 super.i=x;
		 i=y;
		 System.out.println("Base i  ="+super.i+" Derived i  ="+i);
		 
		}
}
public class FinalDemo1 
{

	public static void main(String[] args) {


Derive ob=new Derive();

ob.show(100,200);
	}
	
}

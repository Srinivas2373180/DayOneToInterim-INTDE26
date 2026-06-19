package com.cts.oops;

public abstract class Shape {

	protected final double PI=3.14;
	
	double area;
	abstract void findArea();
	
	void show()
	{
		System.out.println("Area is  :"+area);
	}
}

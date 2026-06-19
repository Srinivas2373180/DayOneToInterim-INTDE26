package com.cts.oops;

public class MethodOverloading 
{

	private int x,y,z,s;
	
	public void add()
	{
		x=10;
		y=20;
		z=30;
		s=x+y+z;
		System.out.println("Sum of without passing parameters "+x+" +"+y+" +"+z+" ="+s);
	}
	

	public void add(int x)
	{
		this.x=x;
		y=2;
		z=3;
		s=x+y+z;
		System.out.println("Sum of  passing 1 parameters "+x+" +"+y+" +"+z+" ="+s);
	}
	

	public void add(int x, int y)
	{
		this.x=x;
		this.y=y;
		z=22;
		s=x+y+z;
		System.out.println("Sum of  passing 2 parameters "+x+" +"+y+" +"+z+" ="+s);
	}
	

	public void add(int x, int y, int z)
	{
		this.x=x;
		this.y=y;
		this.z=z;
		s=x+y+z;
		System.out.println("Sum of  passing 3 parameters "+x+" +"+y+" +"+z+" ="+s);
	}
	
	
}

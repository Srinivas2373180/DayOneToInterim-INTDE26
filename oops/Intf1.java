package com.cts.oops;

public interface Intf1 {

	void m1();
	void m2();
	
	default void show()
	{
		System.out.println("This is show method");
	}
	
	static void disp()
	{
		System.out.println("This is Static method");
	}
}

package com.cts.java8features;

interface interf1
{
	void  method1();
	void method2();
	
	default void displaly()
	{
		System.out.println("Default method implemented");
	}
}
interface interf2
{
	
	void method3();
}
public class InterfaceExample implements interf1,interf2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	@Override
	public void method3() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void method1() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void method2() {
		// TODO Auto-generated method stub
		
	}

}

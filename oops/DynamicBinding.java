package com.cts.oops;

class Vehicle
{
	void run()
	{
		System.out.println("Vehicle is Running !");
	}
}

class Bus extends Vehicle
{
	void run()
	{
		System.out.println("Bus is Running  safely!");
	}
}
public class DynamicBinding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Vehicle ob=new Vehicle();
		ob.run();
		
		
		ob=new Bus();
		ob.run();
	}

}

package com.cts.java8features;

interface Vehicle
{
	 static void honk() {
	        System.out.println("Vehicle honking!");
	    }
}

interface Airplane
{
	 static void honk() {
	        System.out.println("Airplan honking!");
	    }
}

class FlyingCar implements Vehicle,Airplane
{


	
}
public class ConflictResolutionExample {

	public static void main(String[] args) {

		Vehicle.honk();
		Airplane.honk();
	}

}

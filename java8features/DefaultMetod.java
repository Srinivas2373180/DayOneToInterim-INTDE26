package com.cts.java8features;

//when two interfaces are overridden

//Creating Interface One
interface I1{
public default void display()
{
   System.out.println("Interface-1 display");
}
}

//Creating Interface Two
interface I2{

public default void display() 
{
   System.out.println("Interface-2 display");
}
}

public class DefaultMetod implements I1,I2 {

//Interfaces are Overrided
public void display() {

   I1.super.display();
  
   I2.super.display();
}

public static void main(String args[]) {
	DefaultMetod obj = new DefaultMetod();
   obj.display();
}

}
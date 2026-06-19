package com.cts.java8features;

import java.util.Arrays;
import java.util.List;

@FunctionalInterface
interface sample
{
	int display(int x, int y);
	default void show()
	{
		System.out.println("This is default method");
	}
	
	static void demo()
	{
		System.out.println("This is static method");
	}
}

public class LambdaExpressDemo1 
{
	public static void main(String[] args) {

sample s= (a,b) -> a+b;


	System.out.println(s.display(10, 20));
	
	List<String> names = Arrays.asList("Alice", "James", "Makram", "David");
	names.stream()
	     .filter(name -> name.startsWith("A"))
	     .forEach(System.out::println); // Output: AliceList<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");
	names.stream()
	     .filter(name -> name.startsWith("A"))
	     .forEach(System.out::println); // Output: Alice
	
	
	}

}

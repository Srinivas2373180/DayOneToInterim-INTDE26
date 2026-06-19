package com.cts.java8features;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ComparatorDemo {

public static void main(String[] args)
{
		List<String> names = Arrays.asList("John", "Alex", "Mike", "Bob", "Mary");

		System.out.println("Before sorting: " + names);
		
		Collections.sort(names, (String s1, String s2) -> s1.compareTo(s2));
		
		System.out.println("After sorting: " + names);

		}

}



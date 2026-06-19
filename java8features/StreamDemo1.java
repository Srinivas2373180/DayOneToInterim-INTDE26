package com.cts.java8features;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamDemo1 {

	public static void main(String[] args) {

		List<String> items = Arrays.asList("apple", "banana", "orange", "apple", "banana");
	
		//items.forEach(i -> System.out.println(i))
		
		items.forEach(System.out::println);
	}

}

package com.cts.collections;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapDemo {

	public static void main(String[] args) {

		//Map<Integer, String> map=new HashMap<>();
		
		//Map<Integer, String> map=new TreeMap<>();
		Map<Integer, String> map=new LinkedHashMap<>();
		
		map.put(2, "Australia");
		map.put(1, "India");
		map.put(3, "England");
		map.put(4, "New Zealand");
		map.put(3, "Pakistan");
		map.put(6, "South Africa");
		System.out.println(map);
		
		System.out.println(map.values());
		
		System.out.println(map.get(1));
	}

}

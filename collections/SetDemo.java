package com.cts.collections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Set<String> s=new HashSet<String>();
		//Set<String> s=new TreeSet<String>();
		Set<String> s=new LinkedHashSet<String>();
		
		s.add("A");
		s.add("B");
		s.add("C");
		s.add("B");
		s.add("A");
		s.add("B");
		s.add("A");
		s.add("B");
		s.add("X");
		s.add("M");
		s.add("Z");
		s.add("Y");
		System.out.println("Using HashSet elements are :"+s);
		
	}

}

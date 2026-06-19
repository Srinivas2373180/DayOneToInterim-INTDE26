package com.cts.javabasics;

public class StringDemo2 {

	public static void main(String[] args) {

		String s="welcome to Learn Core Java";
		
		System.out.println("String is "+s);
		System.out.println("String Length  :"+s.length());
		
		String s1="apple";
		
		String s2="   APPLE  ";
		
		System.out.println("String -1  :"+s1);
		System.out.println("String -2  :"+s2);
		
		System.out.println("String -1 Length  :"+s1.length());
		System.out.println("String -2 Length  :"+s2.length());
		
		s2=s2.trim();
		System.out.println("After trim String -2 Length  :"+s2.length());
		
		System.out.println("String1 equals String 2 ="+s1.equals(s2));
		
		System.out.println("S1 equalsIngoreCase s2 ="+s1.equalsIgnoreCase(s2));
	
	
		s1.concat(s2);
	
		StringBuilder sb=new StringBuilder("Hello");
		
		sb.append("To All");
		
		System.out.println("After concat s1 is  "+s1);
	
		System.out.println("Using String Builder after concatination " +sb);
	
	
		System.out.println(s1.substring(2));
		System.out.println(s1.substring(2,4));
		
		System.out.println(s1.charAt(2));
		System.out.println(s1.indexOf("l"));
	
		System.out.println(s.indexOf('e', 2));
		
		System.out.println(s.toLowerCase());
		System.out.println(s.toUpperCase());
		
		System.out.println("Replace 'e' with 'E' "+s.replace('e', 'E'));
		
		
		System.out.println(" s contains 'Welcome' ? "+s.contains("welcome"));
		
		
		System.out.println("Last index of 'e' is  :"+s.lastIndexOf('e'));
		
	
		System.out.println("Starts with "+s.startsWith("wel"));
		System.out.println("Ends with "+s.endsWith("ava"));
	}

}

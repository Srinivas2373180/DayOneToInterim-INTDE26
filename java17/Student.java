package com.cts.java17;

public record Student(int sno, String sname,double fees)
{

	public static void main(String[] args) {

		Student s=new Student(111, "Rahul", 3479.45);
		
		System.out.println(s.toString());
		
		System.out.println(s.sname);
		System.out.println(s.fees);

	}

}

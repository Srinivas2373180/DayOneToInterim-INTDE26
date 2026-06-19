package com.cts.oops;

public class Student 
{

	private int studentId;
	private String studentName;
	
	public Student()
	{
		studentId=100;
		studentName="Sam";
		System.out.println("Non parametarized constructor");
	}
	
	public Student(String studentName)
	{
		this.studentName=studentName;
		studentId=222;

		System.out.println("Single Paramerarized constructor !");
	}
	public Student(int studentId, String studentName)
	{
		this.studentId=studentId;
		this.studentName=studentName;
		
		System.out.println("Parametarized constructor");
	}
	
	public void show()
	{
		System.out.println("Student Id :"+studentId+" Student Name "+studentName);
	}
	
}

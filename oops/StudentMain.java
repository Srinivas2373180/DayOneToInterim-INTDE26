package com.cts.oops;

public class StudentMain {

	public static void main(String[] args) {

		Student student=new Student(111,"Rahul");
		student.show();

		Student student1=new Student();
		student1.show();
		Student student2=new Student("XYZ");
		student2.show();
	}

}

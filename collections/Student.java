package com.cts.collections;

import java.util.Comparator;

public class Student  {

	private int studentId;
	private String studentName;
	private int marks;
	
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	public Student(int studentId, String studentName, int marks) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.marks = marks;
	}
	
	@Override
	public String toString() {
		return "\n studentId=" + studentId + ", studentName=" + studentName + ", marks=" + marks ;
	}
	/*
	@Override
	public int compare(Student o1, Student o2) {
		// TODO Auto-generated method stub
		return 0;
	}
	*/
	/*
	@Override
	public int compareTo(Student s) {
		// TODO Auto-generated method stub
		return this.studentId - s.getStudentId() ;
	}
	*/
	
	
}

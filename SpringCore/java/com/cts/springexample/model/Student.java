package com.cts.springexample.model;

public class Student {

	private int stuId;
	private String stuName;
	private String course;
	
	public Student(int stuId, String stuName, String course) {
		super();
		this.stuId = stuId;
		this.stuName = stuName;
		this.course = course;
	}

	@Override
	public String toString() {
		return "Student [stuId=" + stuId + ", stuName=" + stuName + ", course=" + course + "]";
	}
	


}

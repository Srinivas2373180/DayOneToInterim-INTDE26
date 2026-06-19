package com.cts.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Student> l=new ArrayList<Student>();
		
		Student s1=new Student(100,"Rohit",80);
		Student s2=new Student(101,"Dinesh",75);
		
		l.add(s1);
		l.add(s2);
		
		l.add(new Student(102,"Mahesh",67));
		l.add(new Student(103,"Kishore",87));
		
		System.out.println(l);
		
		for(Student s : l)
		{
			System.out.println(s.getStudentId()+"   "+s.getStudentName()+"  "+s.getMarks());
		}
		
		Collections.sort(l,new NameComparator());
		
		System.out.println(l);
		
		
Collections.sort(l,new MarksComparator());
		
		System.out.println(l);
		
	}

}

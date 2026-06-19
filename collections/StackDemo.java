package com.cts.collections;

import java.util.Stack;

//Stack Implementation
public class StackDemo {

	public static void main(String[] args) {

		Stack<String> st=new Stack<>();
		
		System.out.println("Stack elements are :"+st);
		
		System.out.println("IsEmpty :"+st.isEmpty());
		
		st.push("A");
		st.push("B");
		st.push("C");
		
		System.out.println("Stack elements are :"+st);
		
		System.out.println("Peek element is  :"+st.peek());
		
		
		System.out.println(st.search("C"));
		
		st.pop();
		
		System.out.println("Stack elements are :"+st);
		
		System.out.println("Pop element :"+st.pop());
		
		System.out.println("Pop elemnet  :"+st.pop());
		System.out.println("Pop elemnet  :"+st.pop());
			
	}

}

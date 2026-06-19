package com.cts.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class ArrayListDemo {

	public static void main(String[] args) {


		//ArrayList<String> list=new ArrayList<String>();

		LinkedList<String>list=new LinkedList<String>();
		
		System.out.println("ArrayList Size is  :"+list.size());

		System.out.println("ArrayList Elements :"+list);
		
		System.out.println("Is ArrayList isEmpty :"+list.isEmpty());
	
	
		list.add("A");
		list.add("B");
		list.add("C");
		
		System.out.println("ArrayList Size is  :"+list.size());

		System.out.println("ArrayList Elements :"+list);
		
		System.out.println("Is ArrayList isEmpty :"+list.isEmpty());
		
		list.add(2,"Second");

		System.out.println("ArrayList Size is  :"+list.size());

		System.out.println("ArrayList Elements :"+list);
		
		list.remove("B");
		list.remove(1);
		
		System.out.println("ArrayList Size is  :"+list.size());

		System.out.println("ArrayList Elements :"+list);
		
		list.addFirst("First");
		list.addLast("End");
		System.out.println("ArrayList Size is  :"+list.size());

		System.out.println("ArrayList Elements :"+list);
		
	
		list.removeFirst();
		list.removeLast();

		System.out.println("ArrayList Size is  :"+list.size());

		System.out.println("ArrayList Elements :"+list);
		
		System.out.println("Get the 1st Position element :"+list.get(1));
	
		list.set(1, "Cts");

		System.out.println("ArrayList Size is  :"+list.size());

		System.out.println("ArrayList Elements :"+list);
		
		list.add("Rahul");
		list.add("Anil");
		list.add("Sam");

		System.out.println("ArrayList Size is  :"+list.size());

		System.out.println("ArrayList Elements :"+list);

		Iterator<String>i=list.iterator();
		System.out.println("Using Iterator retriving elements :");
		while(i.hasNext())
		{
			System.out.print("  "+i.next());
			
		}
	
		ListIterator<String>ii=list.listIterator();
		
		System.out.println("\nUsing ListIterator, arrayElements (FIFO): ");
		
		while(ii.hasNext())
		{
			System.out.print("   "+ii.next());
		}
		
System.out.println("\nUsing ListIterator, arrayElements (LIFO): ");
		
		while(ii.hasPrevious())
		{
			System.out.print("   "+ii.previous());
		}
		
		
	}

}

package com.cts.oops;

public class MainDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Shape sobj;
	/*	
		Circle c=new Circle();
		Triangle t=new Triangle();
		Rectangle r=new Rectangle();
		
		c.findArea();
		t.findArea();
		r.findArea();
	
	*/
		
		sobj=new Circle();
		sobj.findArea();

		
		sobj=new Triangle();
		sobj.findArea();

		sobj=new Rectangle();
		sobj.findArea();
		
	}

}

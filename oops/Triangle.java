package com.cts.oops;

public class Triangle extends Shape {

	int b,h;
	@Override
	void findArea() {
		// TODO Auto-generated method stub
		
		b=10;
		h=15;
		
		area=0.5*b*h;
		show();
	}

}

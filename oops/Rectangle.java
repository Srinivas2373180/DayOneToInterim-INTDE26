package com.cts.oops;

public class Rectangle extends Shape {

	int l,b;
	@Override
	void findArea() {
		// TODO Auto-generated method stub
		l=7;
		b=2;
		area=l*b;
		show();
	}

}

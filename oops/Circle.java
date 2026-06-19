package com.cts.oops;

public class Circle extends Shape {

	int rad;
	@Override
	void findArea() {
		// TODO Auto-generated method stub
		rad=3;
		area=PI*rad*rad;
		show();
	}

}

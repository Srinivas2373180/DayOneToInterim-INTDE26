package com.cts.exceptionhandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ExceptionDemo1 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		File f=new File("Circle.java");
		
		FileWriter fw=new FileWriter(f);
	}

}

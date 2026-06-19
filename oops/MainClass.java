package com.cts.oops;

public class MainClass {

	public static void main(String[] args) {

Employee employee=new Employee();

System.out.println(employee);

	employee.setEmployeeId(1010);
	employee.setEmployeeName("Rohit");
	employee.setSalary(500400);
	
	
	System.out.println(employee.getEmployeeId());
	System.out.println(employee.getEmployeeName());
	System.out.println(employee.getSalary());
	

	}

}

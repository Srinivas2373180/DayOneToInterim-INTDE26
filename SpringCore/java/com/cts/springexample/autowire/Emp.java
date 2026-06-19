package com.cts.springexample.autowire;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Emp {

	
	private Address address;

	public Address getAddress() {

		return address;
	}



	@Autowired
	@Qualifier("address1")
	public void setAddress(Address address) {
		
		System.out.println("Autowired by Setter Injection");
		this.address = address;
	}

	@Override
	public String toString() {
		return "Emp [address=" + address + "]";
	}

	
	public Emp(Address address) {
		super();
		this.address = address;
		System.out.println("Autowired by parametarized Constructor Injection");
	}


	public Emp() {
		super();
		// TODO Auto-generated constructor stub
	}

	void init()
	{
		System.out.println("Init method is invoked()");
	}

	void destroy()
	{
		System.out.println("Destroy method is invoked()");
	}
}

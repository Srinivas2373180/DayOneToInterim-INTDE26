package com.cts.springexample.model;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;

public class Employ {

	@Autowired
	private String ename;
	private List<String> address;
	private Set<String> job;
	private Map<String,String> dept;
	
	@Autowired
	public void setEname(String ename) {
		this.ename = ename;
	}
	public void setAddress(List<String> address) {
		this.address = address;
	}
	public void setJob(Set<String> job) {
		this.job = job;
	}
	public void setDept(Map<String, String> dept) {
		this.dept = dept;
	}
	@Override
	
	@Autowired
	public String toString() {
		return "Employ [ename=" + ename + ", address=" + address + ", job=" + job + ", dept=" + dept + "]";
	}
	
	
	
	
	
}

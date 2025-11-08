package com.springcore.autowired;

import org.springframework.beans.factory.annotation.Autowired;

public class Employee {
	
	@Autowired
	public Address address;

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Employee [address=" + address + "]";
	}
	

}

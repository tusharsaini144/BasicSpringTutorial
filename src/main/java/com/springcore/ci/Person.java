package com.springcore.ci;

import java.util.List;

public class Person {
	private String name;
	private int id;
	private Certi certificate;
	private List<String>list;
	public Person(String name, int id,Certi ct,List<String> list) {
		
		this.name = name;
		this.id = id;
		this.certificate=ct;
		this.list=list;
	}
	@Override
	public String toString() {
		return this.name +":"+this.id +"CertificateNames:"+this.certificate +"List are:"+list;
	}
	

}

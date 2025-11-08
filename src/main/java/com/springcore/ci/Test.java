package com.springcore.ci;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
    ApplicationContext b=new ClassPathXmlApplicationContext("com/springcore/ci/configci.xml");
    Person p =(Person) b.getBean("Data");
    
    System.out.println(p);
	}

}

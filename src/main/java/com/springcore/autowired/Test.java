package com.springcore.autowired;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
ApplicationContext context=new ClassPathXmlApplicationContext("com/springcore/autowired/autwiredconfig.xml");
Employee employee=(Employee) context.getBean("emp1");
System.out.println(employee);
	}

}

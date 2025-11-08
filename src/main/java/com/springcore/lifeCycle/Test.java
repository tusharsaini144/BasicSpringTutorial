package com.springcore.lifeCycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;


public class Test {

	public static void main(String[] args) {
		AbstractApplicationContext b=new ClassPathXmlApplicationContext("com/springcore/lifeCycle/configci.xml");
		
		Samosa samosa=(Samosa) b.getBean("s1");
	    System.out.println(samosa);
	    b.registerShutdownHook();
	    
	    Example example=(Example) b.getBean("p1");
	    System.out.println(example);
		}

}

package com.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
      public static void main(String[] arg) {
    	  ApplicationContext ctx=new  ClassPathXmlApplicationContext("spring_config.xml");
    	  Karthik l	=(Karthik)ctx.getBean("karthik");
  l.m1();
      }
}

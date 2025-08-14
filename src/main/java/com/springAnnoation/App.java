package com.springAnnoation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           
		ApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
    jaffa d=ctx.getBean(jaffa.class);
   d.hit();
		
		
		
	}

}

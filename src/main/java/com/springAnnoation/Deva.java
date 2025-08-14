package com.springAnnoation;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class Deva implements Ntr {
	public void hitmovie() {
		System.out.println("super");
	}

}

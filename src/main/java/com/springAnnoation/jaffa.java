package com.springAnnoation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class jaffa   {
	@Autowired
    @Qualifier("deva")
      Ntr r;

public Ntr getR() {
	return r;
}

public void setR(Ntr r) {
	this.r = r;
}
public void hit() {
	r.hitmovie();
}
	 
}

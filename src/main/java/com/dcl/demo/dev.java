package com.dcl.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class dev {

//	filed DI
//	@Autowired
//	private Laptop laptop;
//	
	
//	//Constructor injection
//	dev(Laptop laptop){
//		this.laptop=laptop;
//	}
	//Setter injection
	
//	@Autowired
//	private void setter(Laptop laptop) {
//		this.laptop=laptop;
//	}
//	
	@Autowired
	@Qualifier("laptop")
	private Computer computer;
	
	public void run() {
		computer.compile();
	}
}

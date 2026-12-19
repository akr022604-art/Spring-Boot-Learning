package com.dcl.demo;

import org.springframework.stereotype.Component;

@Component
public class Laptop  implements Computer{
 
	@Override
	public void compile() {
		System.out.println("compling with 404 bugs");
	}
}

package com.dcl.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class dev {

	@Autowired
	private Laptop laptop;
	
	public void run() {
		laptop.complie();
	}
}

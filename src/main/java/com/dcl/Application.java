package com.dcl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.dcl.demo.dev;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
	ApplicationContext context=	SpringApplication.run(Application.class, args);
		
		dev d=context.getBean(dev.class);
		d.run();
	}

}

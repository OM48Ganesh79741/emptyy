package com.qsp.fullstack;

import java.applet.AppletContext;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FullstackApplication {

	public static void main(String[] args) {
	ApplicationContext ac=SpringApplication.run(FullstackApplication.class, args);
	   System.out.println("heello");
	}

}

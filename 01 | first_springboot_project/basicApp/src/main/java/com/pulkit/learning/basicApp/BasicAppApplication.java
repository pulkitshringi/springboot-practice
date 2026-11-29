// com/pulkit/learning/basicApp/BasicAppApplication.java
package com.pulkit.learning.basicApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class BasicAppApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(BasicAppApplication.class, args);
		Alien obj = context.getBean(Alien.class);
	}

}

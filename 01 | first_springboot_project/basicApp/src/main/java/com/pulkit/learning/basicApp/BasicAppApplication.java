// com/pulkit/learning/basicApp/BasicAppApplication.java
package com.pulkit.learning.basicApp;

import com.pulkit.learning.basicApp.model.Alien;
import com.pulkit.learning.basicApp.model.Computer;
import com.pulkit.learning.basicApp.model.Laptop;
import com.pulkit.learning.basicApp.service.LaptopService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class BasicAppApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(BasicAppApplication.class, args);
		LaptopService service = context.getBean(LaptopService.class);
		Laptop lap = context.getBean(Laptop.class);
		service.addLaptop(lap);
		System.out.println(service.isGoodForProg(lap));
	}

}

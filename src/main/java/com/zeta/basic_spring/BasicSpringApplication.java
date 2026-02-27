package com.zeta.basic_spring;

import com.zeta.basic_spring.service.OrderService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class BasicSpringApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(BasicSpringApplication.class, args);
//		Entity1 entity=context.getBean(Entity1.class);
//		OrderService service=context.getBean(OrderService.class);
//		service.saveOrder();
//		Entity1 entity2=new Entity1();
//		Entity1 entity3=new Entity1();
//		System.out.println(entity.equals(entity2)); Not to be done
	}

}

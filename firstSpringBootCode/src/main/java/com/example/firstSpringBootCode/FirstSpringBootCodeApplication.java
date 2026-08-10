package com.example.firstSpringBootCode;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FirstSpringBootCodeApplication {

	public static void main(String[] args)
	{
		ApplicationContext context=SpringApplication.run(FirstSpringBootCodeApplication.class, args);
		Student student=context.getBean(Student.class);
		student.rno=21;
		Student student1=context.getBean(Student.class);
		student.show();
		student1.show();
	}

}

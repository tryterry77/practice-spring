package com.kt.techup.practice_spring;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.kt.techup.practice_spring.aop.HelloService;
import com.kt.techup.practice_spring.aop.HelloService_withAspect;

@SpringBootTest
public class HelloServiceTest {

	@Autowired private HelloService helloService;

	@Autowired private HelloService_withAspect helloService_withAspect;

	@Test
	void no_aspect_test(){
		helloService.create();
		helloService.update();
		helloService.delete();
	}

	@Test
	void with_aspect_test(){
		helloService_withAspect.create();
		helloService_withAspect.update();
		helloService_withAspect.delete();
	}
}

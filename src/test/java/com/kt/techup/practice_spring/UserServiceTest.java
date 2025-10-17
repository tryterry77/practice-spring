package com.kt.techup.practice_spring;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.kt.techup.practice_spring.psa.UserServiceImpl;

@SpringBootTest
public class UserServiceTest {
	@Autowired private UserServiceImpl userService;

	@Test
	void userServiceTest(){
		userService.register();
	}
}

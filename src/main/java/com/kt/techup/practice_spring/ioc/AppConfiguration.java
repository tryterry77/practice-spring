package com.kt.techup.practice_spring.ioc;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfiguration {

	@Bean
	public Member getMember(){
		return new Member();
	}
}

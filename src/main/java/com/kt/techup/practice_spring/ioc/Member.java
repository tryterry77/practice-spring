package com.kt.techup.practice_spring.ioc;

import org.springframework.context.annotation.Bean;

public class Member {
	private String name;
	private int age;

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}
}

package com.kt.techup.practice_spring.aop;

import org.springframework.stereotype.Service;

@Service
public class HelloService_withAspect {

	public void create(){
		// 핵심 기능: 생성
		System.out.println("[핵심 기능] create 실행");
	}

	public void update(){
		// 핵심 기능: 생성
		System.out.println("[핵심 기능] update 실행");
	}

	public void delete(){
		// 핵심 기능: 생성
		System.out.println("[핵심 기능] delete 실행");
	}
}

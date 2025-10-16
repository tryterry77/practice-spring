package com.kt.techup.practice_spring.aop;

import org.springframework.stereotype.Service;

@Service
public class HelloService {

	public void create(){
		// 공통 기능(start)
		System.out.println("[공통 기능] 메서드가 실행됩니다.");

		// 핵심 기능: 생성
		System.out.println("[핵심 기능] create 실행");

		// 공통 기능(end)
		System.out.println("[공통 기능] 메서드 실행이 완료되었습니다.");
	}

	public void update(){
		// 공통 기능(start)
		System.out.println("[공통 기능] 메서드가 실행됩니다.");

		// 핵심 기능: 생성
		System.out.println("[핵심 기능] update 실행");

		// 공통 기능(end)
		System.out.println("[공통 기능] 메서드 실행이 완료되었습니다.");
	}

	public void delete(){
		// 공통 기능(start)
		System.out.println("[공통 기능] 메서드가 실행됩니다.");

		// 핵심 기능: 생성
		System.out.println("[핵심 기능] delete 실행");

		// 공통 기능(end)
		System.out.println("[공통 기능] 메서드 실행이 완료되었습니다.");
	}
}

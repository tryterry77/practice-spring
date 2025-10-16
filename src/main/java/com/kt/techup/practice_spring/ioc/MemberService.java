package com.kt.techup.practice_spring.ioc;

import javax.sound.midi.MetaMessage;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.GenericApplicationContext;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Service
public class MemberService {
	private final ApplicationContext applicationContext;
	private final GenericApplicationContext genericApplicationContext;

	private Member member;
	public MemberService(ApplicationContext applicationContext, GenericApplicationContext genericApplicationContext) {
		this.applicationContext = applicationContext;
		this.genericApplicationContext = genericApplicationContext;
	}

	@PostConstruct
	public void init(){
		// printMemberInfo();
		// registerBean();
	}

	private void printMemberInfo() {
		member = applicationContext.getBean(Member.class);
		System.out.println("member = " + member);
	}

	private void registerBean()	{
		System.out.println("registerBean");
		genericApplicationContext.registerBean("memBer", Member.class, Member::new);
		member = genericApplicationContext.getBean("memBer", Member.class);
		System.out.println("member = " + member);
	}

	@PreDestroy
	private void destroy(){
		System.out.println("MemberService Destroy");
	}
}

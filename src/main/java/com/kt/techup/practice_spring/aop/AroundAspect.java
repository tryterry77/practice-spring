package com.kt.techup.practice_spring.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AroundAspect {

	@Around("execution(* com.kt.techup.practice_spring.aop.*withAspect.*(..))")
	public Object common(ProceedingJoinPoint joinPoint) throws Throwable {
		// 공통 기능(start)
		System.out.println("[Aspect Around start] 메서드가 실행됩니다.");

		Object proceed = joinPoint.proceed();
		// 공통 기능(end)
		System.out.println("[Aspect Around end] 메서드 실행이 완료되었습니다.");

		return proceed;
	}
}

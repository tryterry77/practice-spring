package com.kt.techup.practice_spring.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

@Aspect
@Component
public class StopWatchAspect {

	// AOP에는 몇가지 속성이 있다.
	// * 1. Advice: 언제 적용할지 (before, after, around)
	// * 2. Pointcut: 어디에 적용할지 (패키지.메서드.클래스) -> 작성방식이 좀 특이
	// * 3. Joint Point: 실제로 적용되는 지점 (메서드 실행, 예외 발생)
	// 4. Target: Advice가 적용되는 객체 (Bean)
	// 5. Weaving: Advice를 Target에 적용하는 과정

	@Around("execution(* com.kt.techup.practice_spring.aop.NoticeService.*(..))")
	public Object measure(ProceedingJoinPoint joinPoint) throws Throwable {
		StopWatch stopWatch = new StopWatch();

		stopWatch.start();

		Thread.sleep(1000);
		// 실제 메서드 실행
		Object result = joinPoint.proceed();

		stopWatch.stop();
		System.out.println("[AOP] " + joinPoint.getSignature().getName() + " 실행 시간 = " + stopWatch.getTotalTimeSeconds() + "초");

		return result;
	}
}

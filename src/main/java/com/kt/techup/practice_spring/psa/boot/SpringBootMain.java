package com.kt.techup.practice_spring.psa.boot;

public class SpringBootMain {

	//Spring Boot 는

	// 차이점
	// boot : java 기반 설정이 가능하다.
	// spring : xml 기반 설정. java 안댐

	// boot : 내장 was 지원
	// spring : 내장 was 지원 x

	// spring: 설정 자동화 지원
	// boot 설정 자동화 지원 x

	// boot의 목적
	// 다른 것은 신경쓰지말고 비즈니스 문제만 (자바로) 해결해
	// 책임을 명확하게 분리한 프로젝트
	// 프레임워크를 잘 동작하게하는 책임(스프링팀)
	// 비즈니스 문제를 잘 해결할 책임(스프링 사용자)

	// gradle -> groovy 언어로 작성
	// maven -> pom.xml 의존성들을 마크다운으로 자것ㅇ하는 것이 특징 -> 가동성 떨어짐

	// spring devtools - 자동재시작, LiveReload, 템플릿 엔진을 사용하는 환경에서 유용
	// lombok - getter, setter 자동생성 (주의점 있음)
	// spring web - spring을 통한 웹 애플리케이션 개발을 위한 다양한 서드파티를 모아놓음
	// spring reactive web - spring web은 동기적 방식이지만 비동기 방식을 지원함 (WebFlux, jetty)
	// thymeleaf - 템플릿 엔진 (이전에는 jsp를 많이 썻지만 spring에서는 jsp 지원 중단)
	// spring security - spring에서 보안성 추가
	// OAuth2 Client - 카카오 로그인, 구글 로그인과 같은 외부 인증/인가 기능을 추상화
	// OAuth2 Authorization Server - 인증/인가 시스템을 간편하게 구성하는데 지원
	// Spring Data JPA
	// Spring Data JDBC - JPA 성능이 떨어질 경우 사용
	// Spring Data R2DBC - 비동기에 특화된 데이터베이스 적용
	// MyBatis Framework - SQL 기반으로한 데이터 조회 서비스 프레임워크
	// Flyway Migration - 코드 버전 관리를 깃헙에 하듯이 데이터베이스 버전 관리할 수 있도록 지원
	// JOOQ Access Layer - 컴파일러의 도움을 받아 쿼리를 검사
	// H2 Database - 인메모리 데이터베이스 엔진
	// 각 종 DB Driver (PSA 방식으로 구현됨)
	// Spring Data Redis - Redis와 관련된 기능들 간편하게 사용
	// Spring for RabbitMQ - 서비스 간의 메세지큐 기능 지원
	// WebSocket - 실시간 채팅 기능 구현시 사용
	// Spring Batch - 통계 데이터 추출을 자동화할 때 사용
	// Java Mail Sender(PSA) - 메일 보낼 때 사용
	// Spring Cache Abstraction - 캐시 사용
	// Spring Boot Actuator - 스프링 상태를 확인할 수 있는 서드파티. 서버가 잘 실행되었는지 상태가 어떤지 .. 로드밸런서 헬스체크
	// Sentry - 서버 모니터링 툴. 서버 부하량 체크
	// Datadog - Sentry와 유사한 프로그램, 유료 비싸다.
	// Prometheus - 모니터링 툴
	// Spring REST Docs - 프론트 개발자에게 API 사용 설명서 만들때 사용
	// Testcontainers - 테스트 애플리케이션을 도커에 띄워서 실행할 때 사용
	// Config Server, Apache Zookeeper Configuration - MSA와 관련된 기능(추후 재고 관리 시스템에서 어떻게 사용할지 설명)
	// Eureka Server - Spring 팀에서 MSA 구조를 설계한 방식을 netflix에서 사용하고 있고, 이를 패키지로 제공
	// Spring Integration - 다양한 서드파티 기술들
}

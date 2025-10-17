package com.kt.techup.practice_spring.psa;

public class PSAMain {
	public static void main(String[] args) {
		// PSA => Portable Service Abstract
		// 간편한 서비스 추상화

		// 추상화 -> 인터페이스로 되어있고,
		// 구현체가 여러개 있을 수 있음

		// AService -> AServiceImpl1, AServiceImpl2 ..

		// ex)DB
		// RDBMS -> MySQL, PostgreSQL, MSSQL, ,,,

		// 코드로 구현한다고 했을때
		// MysqlServiceImpl, PostgreServiceImpl, MSSqlServiceImpl ..
		// mysql을 쓰다가 postgre로 바꾸는 상황이 발생하면
		// MysqlServiceImpl -> PostgreServiceImpl로 구현코드를 변경해야함


		// 실무 경험
		// @Transactional -> 어떤 DB를 쓰던 트랜잭션을 보장
		// @Cacheable => 어떤 캐시를 쓰던 캐시를 보장
		// mailSender
	}
}

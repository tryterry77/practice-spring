package com.kt.techup.practice_spring.psa;

public class UserServiceImpl_NoPSA {
	// MysqlServiceImple -> PostgreSQLServiceImpl로 변경한다면?
	// 만약 서비스 구현코드가 매우 방대하다면?
	// -> 끔찍
	private final MysqlServiceImpl mysqlService;

	public UserServiceImpl_NoPSA(MysqlServiceImpl mysqlService) {
		this.mysqlService = mysqlService;
	}

	public void register(){
		mysqlService.connect();
		mysqlService.save();
	}
}

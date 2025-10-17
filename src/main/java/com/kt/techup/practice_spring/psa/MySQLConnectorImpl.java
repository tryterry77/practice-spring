package com.kt.techup.practice_spring.psa;

public class MySQLConnectorImpl implements DBConnector{
	@Override
	public void connect() {
		System.out.println("MySQL 연결");

	}

	@Override
	public void save() {
		System.out.println("MySQL에 데이터 저장");

	}

	@Override
	public void delete() {
		System.out.println("MySQL에서 데이터 삭제");

	}
}

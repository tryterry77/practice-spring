package com.kt.techup.practice_spring.psa;

public class PostgreConnectorImpl implements DBConnector{

	@Override
	public void connect() {
		System.out.println("PostgreSQL 연결");

	}

	@Override
	public void save() {
		System.out.println("PostgreSQL에 데이터 저장");

	}

	@Override
	public void delete() {
		System.out.println("PostgreSQL에 데이터 삭제");

	}
}

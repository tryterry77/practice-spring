package com.kt.techup.practice_spring.psa;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// @Configuration
public class DBConnectorSelectFactoryWithValue {
	// PSA -> 환경이 변한다면 설정 파일을 바꿔서 제어 (application.yml, application.yml)
	// 환경이 변하더라도 코드는 절대 바뀌지 않는다.
	// UserService, BannerService, MysqlConnectorImpl, PostgreConnectorImpl
	// application.yml에 저장한 db.select 값을 읽어와서 구현체를 자동으로 고르게 할 것

	// 방법은 여러가지가 있다.
	// 1. @Value("${db.select}") => mysql
	// 2. @ConditionalOnProperty => db.select 값에 따라서 빈등록을 할지 말지 결정

	// SpringEL
	// @Value("${db.select}")
	// private String select;

	public DBConnector dbConnector(@Value("${db.select}") String select){
		if("mysql".equalsIgnoreCase(select)){
			return new MySQLConnectorImpl();
		}else if("postgre".equalsIgnoreCase(select)){
			return new PostgreConnectorImpl();
		}else{
			throw new IllegalArgumentException("없는 db 입니다.");
		}
	}

	@Bean
	@ConditionalOnProperty(prefix = "db", name = "select", havingValue = "mysql", matchIfMissing = true)
	public MySQLConnectorImpl mySQLConnectorImpl(){
		return new MySQLConnectorImpl();
	}

	@Bean
	@ConditionalOnProperty(prefix = "db", name = "select", havingValue = "postgre", matchIfMissing = true)
	public PostgreConnectorImpl postgreConnectorImpl(){
		return new PostgreConnectorImpl();
	}
}

package com.kt.techup.practice_spring.psa;

// DI(Dependency Injection) : 의존성 주입

// 1. 생성자 주입 -> 이것만 쓰기
// 2. 필드 주입 -> @Autowired,
// 3. setter 주입

// 만약 구현체가 2개 이상일 경우에는 어떤 구현체를 주입 받을지 지정해줘야한다.
// @Qualifier -> Service 코드 안에서 지정 (서비스 코드의 변경이 필요해짐)
// @Primary -> DBConnector 코드 안에서 지정 (클라이언트 코드의 변경이 필요해짐)
// ??(이름주입) -> Service 코드의 생성자 파라미터에 어떤 구현체를 받을 것인지 Spring Bean 이름으로 지정(서비스 코드의 변경이 필요해짐)

// 이 문제를 해결하는게 PSA -> Factory 패턴

import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl {
	private final DBConnector dbConnector;

	public UserServiceImpl(DBConnector dbConnector) {
		this.dbConnector = dbConnector;
	}

	public void register(){
		dbConnector.connect();
		dbConnector.save();
		dbConnector.delete();
	}
}

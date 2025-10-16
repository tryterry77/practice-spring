package com.kt.techup.practice_spring.aop;

import org.springframework.stereotype.Service;

@Service
public class NoticeService {

	public void create(){
		System.out.println("공지사항 등록");
	}

	public void update(){
		System.out.println("공지사항 수정");
	}

	public void delete(){
		System.out.println("공지사항 삭제");
	}
}

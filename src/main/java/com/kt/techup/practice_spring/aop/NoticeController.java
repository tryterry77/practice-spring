package com.kt.techup.practice_spring.aop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notice")
public class NoticeController {

	private final NoticeService noticeService;

	public NoticeController(NoticeService noticeService) {
		this.noticeService = noticeService;
	}

	@GetMapping("/create")
	public String create() {
		noticeService.create();
		return "공지사항이 등록되었습니다.";
	}

	@GetMapping("/update")
	public String update() {
		noticeService.update();
		return "공지사항이 수정되었습니다.";
	}

	@GetMapping("/delete")
	public String delete() {
		noticeService.delete();
		return "공지사항이 삭제되었습니다.";
	}

	@GetMapping("/all")
	public String testAll() {
		noticeService.create();
		noticeService.update();
		noticeService.delete();
		return "모든 작업이 완료되었습니다.";
	}
}
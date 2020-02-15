package com.mrliu.code.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mrliu.code.RequestHolder;

@Controller
@RequestMapping("threadLocal")
public class ThreadLocalController {
	@RequestMapping("/test")
	@ResponseBody
	public Long test()
	{
		return RequestHolder.getId();
	}
}

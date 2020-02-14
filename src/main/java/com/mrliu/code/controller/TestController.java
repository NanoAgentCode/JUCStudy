package com.mrliu.code.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
@Slf4j
@RestController
public class TestController {

	@RequestMapping("/test")
	public String test()
	{
		return "test";
	}
}

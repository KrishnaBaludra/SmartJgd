package com.smartjgd.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartjgd.demo.model.JgdResponse;
import com.smartjgd.demo.service.impl.JgdServiceImpl;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api")
public class JgdController {
	
	@Autowired
	private JgdServiceImpl jgdServiceImpl;

	@GetMapping("/jgd")
	public JgdResponse jaiGurudeva() {
		return jgdServiceImpl.jgdService();
	}
}

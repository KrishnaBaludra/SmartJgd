package com.smartjgd.demo.service.impl;

import org.springframework.stereotype.Service;

import com.smartjgd.demo.model.JgdResponse;
import com.smartjgd.demo.service.JgdService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class JgdServiceImpl implements JgdService{

	@Override
	public JgdResponse jgdService() {
		JgdResponse jgd = new JgdResponse();
		
		jgd.setMsg("Jai Guru Deva");
		jgd.setResponse("Balam Guroh Pravartham");
		
		return jgd;
	}

}

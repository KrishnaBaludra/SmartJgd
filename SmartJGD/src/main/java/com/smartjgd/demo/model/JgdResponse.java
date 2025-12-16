package com.smartjgd.demo.model;

import lombok.Data;

@Data
public class JgdResponse {
	
	private String msg;
	private String response;
	
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public String getResponse() {
		return response;
	}
	public void setResponse(String response) {
		this.response = response;
	}
	
	@Override
	public String toString() {
		return "JgdResponse [msg=" + msg + ", response=" + response + "]";
	}
	
	
	
}

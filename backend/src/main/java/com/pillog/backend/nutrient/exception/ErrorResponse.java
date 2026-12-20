package com.pillog.backend.nutrient.exception;

public class ErrorResponse {
	private final String code;
	private final String message;
	
	public ErrorResponse(String code, String message) {
		super();
		this.code = code;
		this.message = message;
	}
	public String getCode() {
		return code;
	}
	public String getMessage() {
		return message;
	}
	
	

}

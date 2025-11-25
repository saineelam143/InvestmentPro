package com.example.AuthService.Dto;

import org.springframework.http.HttpStatus;

public class ErrorResponseDto {
	
	private String apiPath;
	
	private HttpStatus errocode;
	
	private String errorMsg;

	public String getApiPath() {
		return apiPath;
	}

	public void setApiPath(String apiPath) {
		this.apiPath = apiPath;
	}

	public HttpStatus getErrocode() {
		return errocode;
	}

	public void setErrocode(HttpStatus errocode) {
		this.errocode = errocode;
	}

	public String getErrorMsg() {
		return errorMsg;
	}

	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

	public ErrorResponseDto(String apiPath, HttpStatus errocode, String errorMsg) {
		super();
		this.apiPath = apiPath;
		this.errocode = errocode;
		this.errorMsg = errorMsg;
	}

	@Override
	public String toString() {
		return "ErrorResponseDto [apiPath=" + apiPath + ", errocode=" + errocode + ", errorMsg=" + errorMsg + "]";
	}
	
	

}

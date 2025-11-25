package com.example.AuthService.Exception;

public class UserAlreadyExistWithEmail extends RuntimeException{
	

	private static final long serialVersionUID = 1L;

	public UserAlreadyExistWithEmail(String msg)
	{
		super(msg);
	}

}

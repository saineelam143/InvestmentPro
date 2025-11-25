package com.example.AuthService.Exception;

public class UserDetailsNotFound extends RuntimeException{
	
	private static final long serialVersionUID = 1L;
	public UserDetailsNotFound (String msg)
	{
		super(msg);
	}

}

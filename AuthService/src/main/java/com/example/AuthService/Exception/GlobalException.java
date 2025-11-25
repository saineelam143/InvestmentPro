package com.example.AuthService.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.example.AuthService.Dto.ErrorResponseDto;

@ControllerAdvice
public class GlobalException {

	@ExceptionHandler(UserAlreadyExistWithEmail.class)
	public ResponseEntity<ErrorResponseDto> userAlreadyExistWithEmailHandle (UserAlreadyExistWithEmail e ,WebRequest web)
	{
		ErrorResponseDto error = new ErrorResponseDto(web.getDescription(false), HttpStatus.ALREADY_REPORTED, e.getMessage());
		return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(UserDetailsNotFound.class)
	public ResponseEntity<ErrorResponseDto> userDetailsNotFoundHandle (UserDetailsNotFound e,WebRequest web)
	{
		ErrorResponseDto err = new ErrorResponseDto(web.getDescription(false), HttpStatus.NOT_FOUND, e.getMessage());
		return new ResponseEntity<>(err,HttpStatus.NOT_FOUND);
	}
}

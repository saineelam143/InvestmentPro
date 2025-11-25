package com.example.AuthService.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import com.example.AuthService.Dto.UserDto;
import com.example.AuthService.Entities.User;
//import com.example.AuthService.Entities.User;
import com.example.AuthService.Service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthServiceController {
	
	@Autowired 
	private AuthService authService;
	

	@PostMapping("/register")
	public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto)
	{
		User user =authService.saveUser(userDto);
		userDto.setId(user.getId());
		return new ResponseEntity<>(userDto,HttpStatus.CREATED);
		
	}
	
	@GetMapping("/getUserDetails")
	public ResponseEntity<List<UserDto>> getAllUsers(@RequestParam Long id)
	{
		List<UserDto> list = new ArrayList<>();
		list =authService.fetchUsers(id);
		return new ResponseEntity<>(list,HttpStatus.OK);
		
	}
	
	//update user
	@PutMapping("/updateUser")
	public ResponseEntity<UserDto> updateUser(@RequestBody UserDto userdto)
	{
		authService.updateUser(userdto);
		return new ResponseEntity<>(userdto,HttpStatus.OK);	
	}
	
	@DeleteMapping("/deleteUser")
	public ResponseEntity<Boolean> deleteUser(@RequestParam long id)
	{
		Boolean result = true;
		authService.removeUser(id);
		return new ResponseEntity<>(result,HttpStatus.OK);
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> loginUser(@RequestParam String username,@RequestParam String password)
	{
		String token= authService.loginAndValidate(username,password);
		
		return new ResponseEntity<>(token ,HttpStatus.OK);
	}
	

}

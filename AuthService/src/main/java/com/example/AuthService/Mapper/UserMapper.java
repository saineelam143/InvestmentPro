package com.example.AuthService.Mapper;

import com.example.AuthService.Dto.UserDto;
import com.example.AuthService.Entities.User;

public class UserMapper {
	
		public static User userDtoTouserMapper(UserDto userDto ,User user)
		{
			user.setAge(userDto.getAge());
			user.setEmail(userDto.getEmail());
			user.setFullName(userDto.getFullName());
			user.setMobileNumber(userDto.getMobileNumber());
			user.setPassword(userDto.getPassword());
			user.setRoles(userDto.getRoles());
			//user.setStatus(userDto.setStatus()));
			user.setUserName(userDto.getUserName());
			return user;	
		}
		
		public static UserDto userToUserDtoMapper(User user ,UserDto userDto)
		{
			
			userDto.setAge(user.getAge());
			userDto.setEmail(user.getEmail());
			userDto.setFullName(user.getFullName());
			userDto.setMobileNumber(user.getMobileNumber());
			userDto.setPassword(user.getPassword());
			userDto.setRoles(user.getRoles());
			userDto.setUserName(user.getUserName());
			return userDto;
		}

}


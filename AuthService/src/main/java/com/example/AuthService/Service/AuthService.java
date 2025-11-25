package com.example.AuthService.Service;

import org.springframework.stereotype.Service;

import com.example.AuthService.Dto.UserDto;
import com.example.AuthService.Entities.User;
import java.util.List;

@Service
public interface AuthService {
	
	public User saveUser(UserDto userdto);

	public List<UserDto> fetchUsers(Long id);

	public void updateUser(UserDto userdto);

	public void removeUser(long id);

	public String loginAndValidate(String username, String password);
}

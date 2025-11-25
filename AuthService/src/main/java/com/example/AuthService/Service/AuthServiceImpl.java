package com.example.AuthService.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.AuthService.Dto.UserDto;
import com.example.AuthService.Entities.User;
import com.example.AuthService.Exception.UserAlreadyExistWithEmail;
import com.example.AuthService.Exception.UserDetailsNotFound;
import com.example.AuthService.Mapper.UserMapper;
//import com.example.AuthService.Repository.AuthRepository;
import com.example.AuthService.Repository.UserRepository;
import com.example.AuthService.Security.JwtUtility;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{

	@Autowired
	private UserRepository authRepo;
	
	@Autowired
	private JwtUtility jwtutil;
	
	private PasswordEncoder passwordEncoder; 
	
	@Override
	public User saveUser(UserDto userDto) {
		
		Optional<User> u=authRepo.findByUserName(userDto.getUserName());
		if (u.isPresent())
		{
			throw new UserAlreadyExistWithEmail("User is already existed with given user name "+userDto.getUserName());
		}
		
		User user = UserMapper.userDtoTouserMapper(userDto, new User());
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return authRepo.save(user);
	}

	@Override
	public List<UserDto> fetchUsers(Long id) {
		
		List<User> users = new ArrayList<>();
		if (id == null || id ==0)
		{
			users=authRepo.findAll();
		}
		else
		{
			User user = authRepo.findById(id)
			        .orElseThrow(() -> new UserDetailsNotFound("User not there"));
			users.add(user);
		}
		
		List<UserDto> usersDto = new ArrayList<>();
		for ( User user : users)
		{
			UserDto userdto = UserMapper.userToUserDtoMapper(user, new UserDto());
			userdto.setId(user.getId());
			usersDto.add(userdto);
		}
		return usersDto;
		
	}

	@Override
	public void updateUser(UserDto userdto) {
		User user =authRepo.findByUserName(userdto.getUserName())
				.orElseThrow(()->new UserDetailsNotFound("User not exist with user name "+userdto.getUserName()));
		user=UserMapper.userDtoTouserMapper(userdto, user);
		authRepo.save(user);
	}

	@Override
	public void removeUser(long id) {
		
		Optional<User> user =authRepo.findById(id);
		if(!user.isPresent())
		{
			throw new UserDetailsNotFound("User does not exist with given Id");
		}
		authRepo.deleteById((long) user.get().getId());
	}

	@Override
	public String loginAndValidate(String username, String password) {
		
		User user =authRepo.findByUserName(username)
		.orElseThrow(()->new UserDetailsNotFound("User not exist with given email "+username));
		
		if(!passwordEncoder.matches( password,user.getPassword()))
		{
			throw new RuntimeException("invalid Credentails");
		}
		return jwtutil.generateToken(user); // token generation
	}
	

}

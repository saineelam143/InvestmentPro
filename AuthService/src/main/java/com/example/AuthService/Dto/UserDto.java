package com.example.AuthService.Dto;

public class UserDto {
	
	private int id;
	
	private String userName;
	
	private String email;
	
	private String fullName;
	
	private String password;
	
	private String roles;
	
	private String mobileNumber;
	
	private int age;
	

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRoles() {
		return roles;
	}

	public void setRoles(String roles) {
		this.roles = roles;
	}

	public UserDto(int id, String userName, String email, String fullName, String password, String roles,
			String mobileNumber, int age) {
		super();
		this.id = id;
		this.userName = userName;
		this.email = email;
		this.fullName = fullName;
		this.password = password;
		this.roles = roles;
		this.mobileNumber = mobileNumber;
		this.age = age;
	}
	 
	public UserDto()
	{
		
	}

	@Override
	public String toString() {
		return "UserDto [id=" + id + ", userName=" + userName + ", email=" + email + ", fullName=" + fullName
				+ ", password=" + password + ", roles=" + roles + ", mobileNumber=" + mobileNumber + ", age=" + age
				+ "]";
	}
	
	
}

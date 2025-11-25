package com.example.AuthService.Entities;


import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import com.example.AuthService.Enums.Status;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
//import lombok.Data;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@SQLDelete(sql = "UPDATE `user` SET status = 'DEACTIVE' WHERE id = ?")
//@Where(clause = "status <> 'DEACTIVE'")
public class User {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	private String userName;
	
	private String email;
	
	private String fullName;
	
	private String password;
	
	private String roles;
	
	private String mobileNumber;
	
	private int age;
	
	@Enumerated(EnumType.STRING)
	private Status status;
	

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
	
	
	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}
	
	public User()
	{
		
	}

	public User(int id, String userName, String email, String fullName, String password, String roles, String role,
			String mobileNumber, int age, Status status) {
		super();
		this.id = id;
		this.userName = userName;
		this.email = email;
		this.fullName = fullName;
		this.password = password;
		this.roles = roles;
		this.mobileNumber = mobileNumber;
		this.age = age;
		this.status = status;
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", userName=" + userName + ", email=" + email + ", fullName=" + fullName
				+ ", password=" + password + ", roles=" + roles + ", mobileNumber=" + mobileNumber
				+ ", age=" + age + ", status=" + status + "]";
	}
	
	
	
}
